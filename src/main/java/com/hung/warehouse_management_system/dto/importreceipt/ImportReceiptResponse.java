package com.hung.warehouse_management_system.dto.importreceipt;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ImportReceiptResponse {

    private Long importId;
    private String employeeName;
    private String supplierName;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;
    private List<ImportDetailResponse> details;
}
