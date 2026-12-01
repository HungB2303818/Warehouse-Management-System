package com.hung.warehouse_management_system.dto.exportreceipt;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ExportDetailRequest {

    @NotNull
    private Long productId;

    @NotNull
    private BigDecimal quantity;

    private BigDecimal unitPrice;
}
