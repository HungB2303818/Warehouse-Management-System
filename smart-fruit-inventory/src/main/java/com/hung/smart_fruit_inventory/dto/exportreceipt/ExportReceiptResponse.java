package com.hung.smart_fruit_inventory.dto.exportreceipt;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class ExportReceiptResponse {
    private Long employeeId;
    private Long customerId;
    private List<ExportDetailResponse> details;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;
}
