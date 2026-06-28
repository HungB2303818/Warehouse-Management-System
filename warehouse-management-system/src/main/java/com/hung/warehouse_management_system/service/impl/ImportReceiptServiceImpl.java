package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.dto.importreceipt.ImportReceiptRequest;
import com.hung.warehouse_management_system.dto.importreceipt.ImportReceiptResponse;
import com.hung.warehouse_management_system.entity.ImportDetail;
import com.hung.warehouse_management_system.entity.ImportReceipt;
import com.hung.warehouse_management_system.exception.custom.ResourceNotFoundException;
import com.hung.warehouse_management_system.mapper.ImportReceiptMapper;
import com.hung.warehouse_management_system.repository.ImportReceiptRepository;
import com.hung.warehouse_management_system.service.BatchService;
import com.hung.warehouse_management_system.service.ImportReceiptService;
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
