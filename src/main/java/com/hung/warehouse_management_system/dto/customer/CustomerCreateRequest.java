package com.hung.warehouse_management_system.dto.customer;

import com.hung.warehouse_management_system.enums.CustomerType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CustomerCreateRequest {
    @NotBlank
    private String businessName;

    @NotBlank
    private String contactPerson;

    @NotBlank
    private String phone;

    @Email(message =  "Invalid email format")
    @NotBlank
    private String email;

    @NotBlank
    private String address;

    @NotNull
    private CustomerType customerType;
}
