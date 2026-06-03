package com.hung.smart_fruit_inventory.service;


import com.hung.smart_fruit_inventory.dto.product.ProductCreateRequest;
import com.hung.smart_fruit_inventory.dto.product.ProductResponse;
import com.hung.smart_fruit_inventory.dto.product.ProductUpdateRequest;

import java.util.List;

public interface ProductService {
    ProductResponse create(ProductCreateRequest request);
    List<ProductResponse> getAll();
    ProductResponse getById(Long id);
    ProductResponse update(Long id, ProductUpdateRequest request);
    void delete(Long id);
}
