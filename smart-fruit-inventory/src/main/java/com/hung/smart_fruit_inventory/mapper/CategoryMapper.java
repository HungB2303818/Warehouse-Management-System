package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.category.CategoryCreateRequest;
import com.hung.smart_fruit_inventory.dto.category.CategoryResponse;
import com.hung.smart_fruit_inventory.dto.category.CategoryUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Category;

public class CategoryMapper {
    public Category toEntity(CategoryCreateRequest request){
        if(request == null) return null;

        Category category = new Category();
        category.setName(request.getName());
        return category;
    }

    public CategoryResponse toResponse(Category category){
        if(category == null) return null;
        CategoryResponse response = new CategoryResponse();
        response.setCategoryId(category.getCategoryId());
        response.setName(category.getName());

        return response;
    }

    public void updateCategory(CategoryUpdateRequest request, Category category){
        if(request == null || category == null) return;

        if(request.getName() != null){
            category.setName(request.getName());
        }
    }
}
