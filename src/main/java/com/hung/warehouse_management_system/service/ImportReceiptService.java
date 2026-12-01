package com.hung.warehouse_management_system.service;

import com.hung.warehouse_management_system.dto.importreceipt.ImportReceiptRequest;
import com.hung.warehouse_management_system.dto.importreceipt.ImportReceiptResponse;

import java.util.List;

public interface ImportReceiptService {
    ImportReceiptResponse create(ImportReceiptRequest request);
    List<ImportReceiptResponse> getAll();
    ImportReceiptResponse getById(Long id);
}
