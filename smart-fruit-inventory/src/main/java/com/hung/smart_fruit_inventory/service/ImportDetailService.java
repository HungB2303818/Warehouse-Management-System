package com.hung.smart_fruit_inventory.service;

import com.hung.smart_fruit_inventory.dto.importreceipt.ImportDetailRequest;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportDetailResponse;

import java.util.List;

public interface ImportDetailService {
    ImportDetailResponse create(ImportDetailRequest request);
    List<ImportDetailResponse> getAll();
    ImportDetailResponse getById(Long id);
    ImportDetailResponse update(Long id, ImportDetailRequest request);
    void delete(Long id);
}
