package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.dto.batch.BatchResponse;
import com.hung.warehouse_management_system.entity.Batch;
import com.hung.warehouse_management_system.entity.ImportDetail;
import com.hung.warehouse_management_system.entity.ImportReceipt;
import com.hung.warehouse_management_system.exception.custom.ResourceNotFoundException;
import com.hung.warehouse_management_system.mapper.BatchMapper;
import com.hung.warehouse_management_system.repository.BatchRepository;
import com.hung.warehouse_management_system.service.BatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BatchServiceImpl implements BatchService {

    private final BatchRepository batchRepository;
    private final BatchMapper batchMapper;

    @Override
    public BatchResponse createFromImportDetail(ImportDetail importDetail, int detailIndex){
        Batch batch = Batch.builder()
                .batchNumber(
                        generateBatchNumber(importDetail.getImportReceipt(), detailIndex)
                )
                .product(importDetail.getProduct())
                .importDetail(importDetail)
                .importDate(importDetail.getImportReceipt().getCreatedAt())
                .expiryDate(importDetail.getExpiryDate())
                .remainingQuantity(importDetail.getQuantity())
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

    @Override
    @Transactional(readOnly = true)
    public List<BatchResponse> getAll(){
        List<Batch> batches = batchRepository.findAll();
        return batchMapper.toResponseList(batches);
    }

    @Override
    @Transactional(readOnly = true)
    public BatchResponse getById(Long id){
        Batch batch = batchRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Batch not found")
        );
        return batchMapper.toResponse(batch);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BatchResponse> getBatchByProductId(Long productId){
        List<Batch> batches = batchRepository.findByProduct_ProductId(productId);
        return batchMapper.toResponseList(batches);
    }
}
