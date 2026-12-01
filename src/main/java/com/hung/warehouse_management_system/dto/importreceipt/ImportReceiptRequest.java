package com.hung.warehouse_management_system.dto.importreceipt;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class ImportReceiptRequest {

    @NotNull
    private Long employeeId;

    @NotNull
    private Long supplierId;

    private List<ImportDetailRequest> details;

}
