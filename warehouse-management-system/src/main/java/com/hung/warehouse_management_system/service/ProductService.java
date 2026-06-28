package com.hung.warehouse_management_system.service;


import com.hung.warehouse_management_system.dto.product.ProductCreateRequest;
import com.hung.warehouse_management_system.dto.product.ProductResponse;
import com.hung.warehouse_management_system.dto.product.ProductUpdateRequest;

import java.util.List;

public interface ProductService {
    ProductResponse create(ProductCreateRequest request);
    List<ProductResponse> getAll();
    ProductResponse getById(Long id);
    ProductResponse update(Long id, ProductUpdateRequest request);
    void delete(Long id);
}
