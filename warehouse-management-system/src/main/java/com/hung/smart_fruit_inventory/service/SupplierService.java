package com.hung.smart_fruit_inventory.service;

import com.hung.smart_fruit_inventory.dto.supplier.SupplierCreateRequest;
import com.hung.smart_fruit_inventory.dto.supplier.SupplierResponse;
import com.hung.smart_fruit_inventory.dto.supplier.SupplierUpdateRequest;

import java.util.List;

public interface SupplierService {
    SupplierResponse create(SupplierCreateRequest request);
    List<SupplierResponse> getAll();
    SupplierResponse getById(Long id);
    SupplierResponse update(Long id, SupplierUpdateRequest request);
    void delete(Long id);
}
