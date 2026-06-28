package com.hung.smart_fruit_inventory.service;

import com.hung.smart_fruit_inventory.dto.batch.BatchResponse;
import com.hung.smart_fruit_inventory.entity.ImportDetail;
import com.hung.smart_fruit_inventory.entity.Product;

import java.util.List;

public interface BatchService {
    BatchResponse createFromImportDetail(ImportDetail importDetail, int detailIndex);
    BatchResponse getById(Long id);
    List<BatchResponse> getAll();
    List<BatchResponse> getBatchByProductId(Long productId);
}
