package com.hung.smart_fruit_inventory.dto.customer;

import com.hung.smart_fruit_inventory.enums.CustomerType;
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
