package com.hung.smart_fruit_inventory.service;

import com.hung.smart_fruit_inventory.dto.employee.EmployeeCreateRequest;
import com.hung.smart_fruit_inventory.dto.employee.EmployeeResponse;
import com.hung.smart_fruit_inventory.dto.employee.EmployeeUpdateRequest;

import java.util.List;


public interface EmployeeService {
    EmployeeResponse create(EmployeeCreateRequest request);
    List<EmployeeResponse> getAll();
    EmployeeResponse getById(Long id);
    EmployeeResponse update(Long id, EmployeeUpdateRequest request);
    void delete(Long id);
}
