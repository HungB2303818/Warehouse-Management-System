package com.hung.smart_fruit_inventory.dto.exportbatchdetail;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ExportBatchDetailResponse {
    private Long id;
    private Long batchId;
    private Long exportDetailId;
    private BigDecimal quantity;
}
