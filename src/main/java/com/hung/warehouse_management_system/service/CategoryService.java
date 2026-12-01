package com.hung.warehouse_management_system.service;

import com.hung.warehouse_management_system.dto.category.CategoryCreateRequest;
import com.hung.warehouse_management_system.dto.category.CategoryResponse;
import com.hung.warehouse_management_system.dto.category.CategoryUpdateRequest;

import java.util.List;

public interface CategoryService {
    CategoryResponse create(CategoryCreateRequest request);
    List<CategoryResponse> getAll();
    CategoryResponse getById(Long id);
    CategoryResponse update(Long id, CategoryUpdateRequest request);
    void delete(Long id);
}
