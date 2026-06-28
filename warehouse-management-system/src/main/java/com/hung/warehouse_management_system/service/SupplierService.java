package com.hung.warehouse_management_system.service;

import com.hung.warehouse_management_system.dto.supplier.SupplierCreateRequest;
import com.hung.warehouse_management_system.dto.supplier.SupplierResponse;
import com.hung.warehouse_management_system.dto.supplier.SupplierUpdateRequest;

import java.util.List;

public interface SupplierService {
    SupplierResponse create(SupplierCreateRequest request);
    List<SupplierResponse> getAll();
    SupplierResponse getById(Long id);
    SupplierResponse update(Long id, SupplierUpdateRequest request);
    void delete(Long id);
}
