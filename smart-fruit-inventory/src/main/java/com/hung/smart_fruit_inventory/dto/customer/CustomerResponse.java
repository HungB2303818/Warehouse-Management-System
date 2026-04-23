package com.hung.smart_fruit_inventory.dto.customer;

import com.hung.smart_fruit_inventory.enums.CommonStatus;
import com.hung.smart_fruit_inventory.enums.CustomerType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CustomerResponse {

    private String businessName;
    private String contactPerson;
    private String phone;
    private String email;
    private String address;
    private CustomerType customerType;
    private CommonStatus status;
}
