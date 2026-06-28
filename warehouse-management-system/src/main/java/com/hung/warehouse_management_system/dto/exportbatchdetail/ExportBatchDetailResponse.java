package com.hung.warehouse_management_system.dto.exportbatchdetail;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ExportBatchDetailResponse {
    private Long id;
    private Long batchId;
    private Long exportDetailId;
    private BigDecimal quantity;
}
