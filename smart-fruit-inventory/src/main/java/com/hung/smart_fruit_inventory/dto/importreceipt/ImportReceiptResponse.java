package com.hung.smart_fruit_inventory.dto.importreceipt;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class ImportReceiptResponse {

    private Long importId;
    private Long employeeId;
    private Long supplierId;
    private List<ImportDetailResponse> details;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;
}
