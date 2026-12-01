package com.hung.warehouse_management_system.dto.importreceipt;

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
