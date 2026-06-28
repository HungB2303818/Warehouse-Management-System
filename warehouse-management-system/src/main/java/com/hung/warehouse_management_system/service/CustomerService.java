package com.hung.warehouse_management_system.service;

import com.hung.warehouse_management_system.dto.customer.CustomerCreateRequest;
import com.hung.warehouse_management_system.dto.customer.CustomerResponse;
import com.hung.warehouse_management_system.dto.customer.CustomerUpdateRequest;

import java.util.List;

public interface CustomerService {
    CustomerResponse create(CustomerCreateRequest request);
    List<CustomerResponse> getAll();
    List<CustomerResponse> getByContactPerson(String contactPerson);
    CustomerResponse update(Long id, CustomerUpdateRequest request);
    void delete(Long id);
}
