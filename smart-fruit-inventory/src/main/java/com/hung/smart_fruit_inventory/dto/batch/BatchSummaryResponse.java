package com.hung.smart_fruit_inventory.dto.batch;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class BatchSummaryResponse {

    private Long id;

    private String batchNumber;

    private LocalDate expiryDate;

    private BigDecimal remainingQuantity;
}
