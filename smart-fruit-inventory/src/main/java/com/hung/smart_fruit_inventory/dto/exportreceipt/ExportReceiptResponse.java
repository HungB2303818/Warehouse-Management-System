package com.hung.smart_fruit_inventory.dto.exportreceipt;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ExportReceiptResponse {

    private Long exportId;
    private Long employeeId;
    private Long customerId;
    private List<ExportDetailResponse> details;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;
}
