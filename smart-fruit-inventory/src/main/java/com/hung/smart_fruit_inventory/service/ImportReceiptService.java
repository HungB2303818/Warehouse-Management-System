package com.hung.smart_fruit_inventory.service;

import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptRequest;
import com.hung.smart_fruit_inventory.dto.importreceipt.ImportReceiptResponse;

import java.util.List;

public interface ImportReceiptService {
    ImportReceiptResponse create(ImportReceiptRequest request);
    List<ImportReceiptResponse> getAll();
    ImportReceiptResponse getById(Long id);
    ImportReceiptResponse update(Long id, ImportReceiptRequest request);
    void delete(Long id);
}
