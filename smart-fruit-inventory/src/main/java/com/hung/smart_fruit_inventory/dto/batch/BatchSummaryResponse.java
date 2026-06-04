package com.hung.smart_fruit_inventory.dto.batch;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class BatchSummaryResponse {

    private Long id;

    private String batchNumber;

    private LocalDate expiryDate;

    private Integer quantity;
}
