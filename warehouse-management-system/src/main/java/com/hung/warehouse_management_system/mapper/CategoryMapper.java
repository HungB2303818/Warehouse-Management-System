package com.hung.warehouse_management_system.mapper;

import com.hung.warehouse_management_system.dto.category.CategoryCreateRequest;
import com.hung.warehouse_management_system.dto.category.CategoryResponse;
import com.hung.warehouse_management_system.dto.category.CategoryUpdateRequest;
import com.hung.warehouse_management_system.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;


@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface CategoryMapper {
    Category toEntity(CategoryCreateRequest request);
    CategoryResponse toResponse(Category category);
    List<CategoryResponse> toResponseList(List<Category> categories);
    void updateCategory(CategoryUpdateRequest request, @MappingTarget Category category);
}
