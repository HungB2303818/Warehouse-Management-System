package com.hung.smart_fruit_inventory.dto.importreceipt;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public class ImportReceiptRequest {

    @NotNull
    private Long employeeId;

    @NotNull
    private Long supplierId;

    private List<ImportDetailRequest> details;

}
