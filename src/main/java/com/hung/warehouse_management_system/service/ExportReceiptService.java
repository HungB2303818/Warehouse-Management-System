package com.hung.warehouse_management_system.service;

import com.hung.warehouse_management_system.dto.exportreceipt.ExportReceiptRequest;
import com.hung.warehouse_management_system.dto.exportreceipt.ExportReceiptResponse;

import java.util.List;

public interface ExportReceiptService {
    public ExportReceiptResponse create(ExportReceiptRequest request);
    public List<ExportReceiptResponse> getAll();
}
