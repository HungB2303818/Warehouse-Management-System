package com.hung.smart_fruit_inventory.dto.exportreceipt;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ExportDetailResponse {

    private Long productId;
    private BigDecimal unitPrice;
    private BigDecimal quantity;
    private BigDecimal subTotal;
}
