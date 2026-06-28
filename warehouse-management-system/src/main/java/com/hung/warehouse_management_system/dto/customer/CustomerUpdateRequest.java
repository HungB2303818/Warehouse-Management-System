package com.hung.warehouse_management_system.dto.customer;

import com.hung.warehouse_management_system.enums.CustomerType;
import jakarta.validation.constraints.Email;

public class CustomerUpdateRequest {
    private String businessName;
    private String contactPerson;
    private String phone;

    @Email(message =  "Invalid email format")
    private String email;
    private String address;
    private CustomerType customerType;
}
