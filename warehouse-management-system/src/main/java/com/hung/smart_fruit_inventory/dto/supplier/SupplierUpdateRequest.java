package com.hung.smart_fruit_inventory.dto.supplier;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SupplierUpdateRequest {
    private String supplierName;
    private String phone;
    private String email;
    private String address;
}
