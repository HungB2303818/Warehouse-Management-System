package com.hung.smart_fruit_inventory.dto.importreceipt;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ImportReceiptResponse {

    private Long importId;
    private Long employeeId;
    private Long supplierId;
    private List<ImportDetailResponse> details;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;
}
