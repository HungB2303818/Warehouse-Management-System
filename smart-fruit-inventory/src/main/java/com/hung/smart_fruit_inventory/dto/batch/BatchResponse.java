package com.hung.smart_fruit_inventory.dto.batch;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class BatchResponse {
    private Long id;
    private String batchNumber;
    private Long productId;
    private String productName;

    private Long importDetailId;

    private LocalDate importDate;
    private LocalDate expiryDate;

    private BigDecimal remainingQuantity;
}
