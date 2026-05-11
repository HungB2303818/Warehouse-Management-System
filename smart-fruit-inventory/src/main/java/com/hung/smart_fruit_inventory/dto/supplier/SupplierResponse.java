package com.hung.smart_fruit_inventory.dto.supplier;

import com.hung.smart_fruit_inventory.enums.CommonStatus;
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
