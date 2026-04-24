package com.hung.smart_fruit_inventory.dto.importreceipt;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ImportDetailResponse {
    private Long productId;
    private BigDecimal quantity;
    private BigDecimal unitPrice;
    private LocalDate expiryDate;
}
