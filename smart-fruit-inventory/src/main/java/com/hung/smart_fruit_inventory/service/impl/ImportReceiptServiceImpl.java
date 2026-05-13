package com.hung.smart_fruit_inventory.service.impl;

import com.hung.smart_fruit_inventory.dto.importreceipt.ImportDetailResponse;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptRequest;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptResponse;
import com.hung.smart_fruit_inventory.entity.ImportDetail;
import com.hung.smart_fruit_inventory.entity.ImportReceipt;
import com.hung.smart_fruit_inventory.exception.custom.ResourceNotFoundException;
import com.hung.smart_fruit_inventory.mapper.ImportReceiptMapper;
import com.hung.smart_fruit_inventory.repository.ImportReceiptRepository;
import com.hung.smart_fruit_inventory.service.ImportReceiptService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImportReceiptServiceImpl implements ImportReceiptService {

    private final ImportReceiptRepository importReceiptRepository;
    private final ImportReceiptMapper importReceiptMapper;

    @Override
    public ImportReceiptResponse create(ImportReceiptRequest request){
        ImportReceipt receipt = importReceiptMapper.toEntity(request);
        importReceiptRepository.save(receipt);
        return importReceiptMapper.toResponse(receipt);
    }

    @Override
    public List<ImportReceiptResponse> getAll(){
        List<ImportReceipt> receipts = importReceiptRepository.findAll();
        return importReceiptMapper.toResponseList(receipts);
    }

    @Override
    public ImportReceiptResponse getById(Long id){
        ImportReceipt receipt = importReceiptRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Import receipt not found!"));
        return importReceiptMapper.toResponse(receipt);
    }

    public ImportReceiptResponse update(Long id, ImportReceiptRequest request){
        ImportReceipt receipt = importReceiptRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Import receipt not found!"));
        importReceiptMapper.update(request, receipt);
        return importReceiptMapper.toResponse(receipt);
    }

    public void delete(Long id){
        if(!importReceiptRepository.existsById(id)){
            throw new ResourceNotFoundException("Import receipt not found!");
        }
        importReceiptRepository.deleteById(id);
    }
}
