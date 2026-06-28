package com.hung.smart_fruit_inventory.dto.exportreceipt;

import com.hung.smart_fruit_inventory.enums.Unit;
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
