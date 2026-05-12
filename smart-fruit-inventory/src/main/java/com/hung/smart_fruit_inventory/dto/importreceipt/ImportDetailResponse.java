package com.hung.smart_fruit_inventory.dto.importreceipt;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ImportDetailResponse {

    private Long importId;
    private Long productId;
    private BigDecimal quantity;
    private BigDecimal unitPrice;
    private LocalDate expiryDate;
}
