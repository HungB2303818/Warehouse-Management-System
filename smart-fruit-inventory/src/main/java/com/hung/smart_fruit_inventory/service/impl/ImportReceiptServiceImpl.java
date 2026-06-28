package com.hung.smart_fruit_inventory.service.impl;

import com.hung.smart_fruit_inventory.dto.importreceipt.ImportDetailResponse;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptRequest;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptResponse;
import com.hung.smart_fruit_inventory.entity.ImportDetail;
import com.hung.smart_fruit_inventory.entity.ImportReceipt;
import com.hung.smart_fruit_inventory.exception.custom.ResourceNotFoundException;
import com.hung.smart_fruit_inventory.mapper.ImportReceiptMapper;
import com.hung.smart_fruit_inventory.repository.EmployeeRepository;
import com.hung.smart_fruit_inventory.repository.ImportReceiptRepository;
import com.hung.smart_fruit_inventory.repository.SupplierRepository;
import com.hung.smart_fruit_inventory.service.BatchService;
import com.hung.smart_fruit_inventory.service.EmployeeService;
import com.hung.smart_fruit_inventory.service.ImportReceiptService;
import com.hung.smart_fruit_inventory.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ImportReceiptServiceImpl implements ImportReceiptService {

    private final ImportReceiptRepository importReceiptRepository;
    private final ImportReceiptMapper importReceiptMapper;
    private final BatchService batchService;


    @Override
    @Transactional
    public ImportReceiptResponse create(ImportReceiptRequest request){

        ImportReceipt receipt = importReceiptMapper.toEntity(request);


        if(receipt.getDetails() != null && !receipt.getDetails().isEmpty()){
            BigDecimal totalAmount = BigDecimal.ZERO;
            for(ImportDetail detail : receipt.getDetails()){

                BigDecimal subtotal = detail.getUnitPrice().multiply(detail.getQuantity());
                detail.setSubtotal(subtotal);

                totalAmount = totalAmount.add(subtotal);

                //Thiết lập mqh 2 chiều
                detail.setImportReceipt(receipt);
            }

            receipt.setTotalAmount(totalAmount);
        }
        else{
            throw new IllegalArgumentException("Import receipt must contain atleast 1 item");
        }
        var savedReceipt = importReceiptRepository.save(receipt);

        //Lưu vào Batch
        int detailIndex = 1;
        for(ImportDetail detail : savedReceipt.getDetails()){
            batchService.createFromImportDetail(detail, detailIndex++);
        }

        return importReceiptMapper.toResponse(savedReceipt);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ImportReceiptResponse> getAll(){
        List<ImportReceipt> receipts = importReceiptRepository.findAll();
        return importReceiptMapper.toResponseList(receipts);
    }

    @Override
    @Transactional(readOnly = true)
    public ImportReceiptResponse getById(Long id){
        ImportReceipt receipt = importReceiptRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Import receipt not found!"));
        return importReceiptMapper.toResponse(receipt);
    }

}
