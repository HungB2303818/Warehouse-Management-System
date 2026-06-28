package com.hung.smart_fruit_inventory.service;

import com.hung.smart_fruit_inventory.dto.customer.CustomerCreateRequest;
import com.hung.smart_fruit_inventory.dto.customer.CustomerResponse;
import com.hung.smart_fruit_inventory.dto.customer.CustomerUpdateRequest;
import com.hung.smart_fruit_inventory.repository.CustomerRepository;

import java.util.List;

public interface CustomerService {
    CustomerResponse create(CustomerCreateRequest request);
    List<CustomerResponse> getAll();
    List<CustomerResponse> getByContactPerson(String contactPerson);
    CustomerResponse update(Long id, CustomerUpdateRequest request);
    void delete(Long id);
}
