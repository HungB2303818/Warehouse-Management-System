package com.hung.smart_fruit_inventory.dto.importreceipt;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ImportDetailResponse {

    private Long id;
    private String productName;
    private BigDecimal quantity;
    private BigDecimal unitPrice;
    private BigDecimal subtotal;
    private LocalDate expiryDate;
}
