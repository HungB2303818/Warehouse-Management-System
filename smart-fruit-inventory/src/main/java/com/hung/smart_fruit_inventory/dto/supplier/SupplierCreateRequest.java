package com.hung.smart_fruit_inventory.dto.supplier;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SupplierCreateRequest {
    @NotBlank
    private String supplierName;

    @NotBlank
    private String phone;
    
    @NotBlank
    private String email;

    @NotBlank
    private String address;

}
