package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.dto.batch.BatchResponse;
import com.hung.warehouse_management_system.entity.Batch;
import com.hung.warehouse_management_system.entity.ImportDetail;
import com.hung.warehouse_management_system.entity.Product;
import com.hung.warehouse_management_system.exception.custom.ResourceNotFoundException;
import com.hung.warehouse_management_system.mapper.BatchMapper;
import com.hung.warehouse_management_system.repository.BatchRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BatchServiceImplTest {

    @Mock
    private BatchRepository batchRepository;

    @Mock
    private BatchMapper batchMapper;

    @InjectMocks
    private BatchServiceImpl batchService;

    @Test
    void getAll_returnsMappedBatches() {
        Batch batch = sampleBatch();
        BatchResponse response = sampleResponse();
        when(batchRepository.findAll()).thenReturn(List.of(batch));
        when(batchMapper.toResponseList(List.of(batch))).thenReturn(List.of(response));

        List<BatchResponse> result = batchService.getAll();

        assertThat(result).containsExactly(response);
        verify(batchRepository).findAll();
        verify(batchMapper).toResponseList(List.of(batch));
    }

    @Test
    void getById_returnsMappedBatch_whenFound() {
        Batch batch = sampleBatch();
        BatchResponse response = sampleResponse();
        when(batchRepository.findById(1L)).thenReturn(Optional.of(batch));
        when(batchMapper.toResponse(batch)).thenReturn(response);

        BatchResponse result = batchService.getById(1L);

        assertThat(result).isEqualTo(response);
        verify(batchRepository).findById(1L);
    }

    @Test
    void getById_throwsResourceNotFound_whenMissing() {
        when(batchRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> batchService.getById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Batch not found");
    }

    @Test
    void getBatchByProductId_returnsMappedBatches() {
        Batch batch = sampleBatch();
        BatchResponse response = sampleResponse();
        when(batchRepository.findByProduct_ProductId(2L)).thenReturn(List.of(batch));
        when(batchMapper.toResponseList(List.of(batch))).thenReturn(List.of(response));

        List<BatchResponse> result = batchService.getBatchByProductId(2L);

        assertThat(result).containsExactly(response);
        verify(batchRepository).findByProduct_ProductId(2L);
    }

    private Batch sampleBatch() {
        Product product = new Product();
        product.setProductId(2L);
        product.setName("Sample Product");
        ImportDetail importDetail = new ImportDetail();
        importDetail.setId(10L);
        return Batch.builder()
                .id(1L)
                .batchNumber("IMP00001-B01")
                .product(product)
                .importDetail(importDetail)
                .importDate(LocalDateTime.of(2026, 12, 1, 10, 0))
                .expiryDate(LocalDate.of(2027, 12, 1))
                .remainingQuantity(BigDecimal.TEN)
                .build();
    }

    private BatchResponse sampleResponse() {
        return BatchResponse.builder()
                .id(1L)
                .batchNumber("IMP00001-B01")
                .productId(2L)
                .productName("Sample Product")
                .importDetailId(10L)
                .importDate(LocalDate.of(2026, 12, 1))
                .expiryDate(LocalDate.of(2027, 12, 1))
                .remainingQuantity(BigDecimal.TEN)
                .build();
    }
}
