package com.hung.warehouse_management_system.service;


import com.hung.warehouse_management_system.dto.common.PageResponse;
import com.hung.warehouse_management_system.dto.product.ProductCreateRequest;
import com.hung.warehouse_management_system.dto.product.ProductResponse;
import com.hung.warehouse_management_system.dto.product.ProductUpdateRequest;
import com.hung.warehouse_management_system.enums.ProductStatus;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    ProductResponse create(ProductCreateRequest request);

    /** Unpaged list, intended for dropdowns and dashboards. */
    List<ProductResponse> getAll();

    /** Paged search by product/category name and optional status. */
    PageResponse<ProductResponse> search(String keyword, ProductStatus status, Pageable pageable);

    ProductResponse getById(Long id);
    ProductResponse update(Long id, ProductUpdateRequest request);
    void delete(Long id);
}
