package com.hung.smart_fruit_inventory.service;

import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportReceiptRequest;
import com.hung.smart_fruit_inventory.dto.exportreceipt.ExportReceiptResponse;

public interface ExportReceiptService {
    public ExportReceiptResponse create(ExportReceiptRequest request);
}
