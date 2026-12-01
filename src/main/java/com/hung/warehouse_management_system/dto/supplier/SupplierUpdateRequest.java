package com.hung.warehouse_management_system.dto.supplier;

import lombok.Data;

@Data
public class SupplierUpdateRequest {
    private String supplierName;
    private String phone;
    private String email;
    private String address;
}
