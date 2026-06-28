package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.category.CategoryCreateRequest;
import com.hung.smart_fruit_inventory.dto.category.CategoryResponse;
import com.hung.smart_fruit_inventory.dto.category.CategoryUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Category;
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
