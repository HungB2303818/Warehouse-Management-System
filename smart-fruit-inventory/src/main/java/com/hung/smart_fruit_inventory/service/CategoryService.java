package com.hung.smart_fruit_inventory.service;

import com.hung.smart_fruit_inventory.dto.category.CategoryCreateRequest;
import com.hung.smart_fruit_inventory.dto.category.CategoryResponse;
import com.hung.smart_fruit_inventory.dto.category.CategoryUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Category;

import java.util.List;

public interface CategoryService {
    CategoryResponse create(CategoryCreateRequest request);
    List<CategoryResponse> getAll();
    CategoryResponse getById(Long id);
    CategoryResponse update(Long id, CategoryUpdateRequest request);
    void delete(Long id);
}
