package com.hung.warehouse_management_system.dto.supplier;

import com.hung.warehouse_management_system.enums.CommonStatus;
import lombok.Data;

@Data
public class SupplierResponse {
    private Long supplierId;
    private String supplierName;
    private String phone;
    private String email;
    private String address;
    private CommonStatus status;
}
