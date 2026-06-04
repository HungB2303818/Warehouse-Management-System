package com.hung.smart_fruit_inventory.service.impl;

import com.hung.smart_fruit_inventory.dto.batch.BatchResponse;
import com.hung.smart_fruit_inventory.entity.Batch;
import com.hung.smart_fruit_inventory.entity.ImportDetail;
import com.hung.smart_fruit_inventory.entity.ImportReceipt;
import com.hung.smart_fruit_inventory.entity.Product;
import com.hung.smart_fruit_inventory.exception.custom.ResourceNotFoundException;
import com.hung.smart_fruit_inventory.mapper.BatchMapper;
import com.hung.smart_fruit_inventory.repository.BatchRepository;
import com.hung.smart_fruit_inventory.service.BatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BatchServiceImpl implements BatchService {

    private BatchRepository batchRepository;
    private final BatchMapper batchMapper;

    public BatchResponse createFromImportDetail(ImportDetail importDetail, int detailIndex){
        Batch batch = Batch.builder()
                .batchNumber(
                        generateBatchNumber(importDetail.getImportReceipt(), detailIndex)
                )
                .product(importDetail.getProduct())
                .importDetail(importDetail)
                .importDate(importDetail.getImportReceipt().getCreatedAt())
                .expiryDate(importDetail.getExpiryDate())
                .quantity(importDetail.getQuantity())
                .build();

        return batchMapper.toResponse(batchRepository.save(batch));
    }

    private String generateBatchNumber(
        ImportReceipt receipt,
        int detailIndex
    ){
        return String.format(
                "IMP%05d-B%02d",
                receipt.getImportId(),
                detailIndex
        );
    }

    public BatchResponse getById(Long id){
        Batch batch = batchRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Batch not found")
        );
        return batchMapper.toResponse(batch);
    }

    public List<BatchResponse> getBatchByProduct(Product product){
        List<Batch> batches = batchRepository.findByProduct(product);
        return batchMapper.toResponseList(batches);
    }
}
