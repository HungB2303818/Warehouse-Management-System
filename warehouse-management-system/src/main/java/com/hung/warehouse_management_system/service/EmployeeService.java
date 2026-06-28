package com.hung.warehouse_management_system.service;

import com.hung.warehouse_management_system.dto.employee.EmployeeCreateRequest;
import com.hung.warehouse_management_system.dto.employee.EmployeeResponse;
import com.hung.warehouse_management_system.dto.employee.EmployeeUpdateRequest;

import java.util.List;


public interface EmployeeService {
    EmployeeResponse create(EmployeeCreateRequest request);
    List<EmployeeResponse> getAll();
    EmployeeResponse getById(Long id);
    EmployeeResponse update(Long id, EmployeeUpdateRequest request);
    void delete(Long id);
}
