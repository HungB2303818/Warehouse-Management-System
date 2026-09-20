package com.hung.warehouse_management_system.dto.customer;

import com.hung.warehouse_management_system.enums.CommonStatus;
import com.hung.warehouse_management_system.enums.CustomerType;
import lombok.Data;

@Data
public class CustomerResponse {

    private String customerId;
    private String businessName;
    private String contactPerson;
    private String phone;
    private String email;
    private String address;
    private CustomerType customerType;
    private CommonStatus status;
}
