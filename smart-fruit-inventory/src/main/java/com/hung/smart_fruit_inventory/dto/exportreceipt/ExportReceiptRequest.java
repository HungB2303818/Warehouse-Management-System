package com.hung.smart_fruit_inventory.dto.exportreceipt;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public class ExportReceiptRequest {

    @NotNull
    private Long employeeId;

    @NotNull
    private Long customerId;

    private List<ExportDetailRequest> details;
}
