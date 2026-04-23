package com.hung.smart_fruit_inventory.dto.exportreceipt;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class ExportDetailRequest {

    @NotNull
    private Long productId;

    @NotNull
    private BigDecimal unitPrice;

    @NotNull
    private BigDecimal quantity;
}
