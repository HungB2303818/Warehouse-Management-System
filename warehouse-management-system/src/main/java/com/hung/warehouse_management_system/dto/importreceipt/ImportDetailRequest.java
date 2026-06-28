package com.hung.warehouse_management_system.dto.importreceipt;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ImportDetailRequest {
    @NotNull
    private Long productId;

    @NotNull
    @Min(1)
    private BigDecimal quantity;

    @NotNull
    private BigDecimal unitPrice;

    @NotNull
    private LocalDate expiryDate;

}
