package com.hung.warehouse_management_system.service;

import com.hung.warehouse_management_system.dto.batch.BatchResponse;
import com.hung.warehouse_management_system.entity.ImportDetail;

import java.util.List;

public interface BatchService {
    BatchResponse createFromImportDetail(ImportDetail importDetail, int detailIndex);
    BatchResponse getById(Long id);
    List<BatchResponse> getAll();
    List<BatchResponse> getBatchByProductId(Long productId);
}
