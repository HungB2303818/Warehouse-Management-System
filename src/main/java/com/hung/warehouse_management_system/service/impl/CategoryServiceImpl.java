package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.dto.category.CategoryCreateRequest;
import com.hung.warehouse_management_system.dto.category.CategoryResponse;
import com.hung.warehouse_management_system.dto.category.CategoryUpdateRequest;
import com.hung.warehouse_management_system.exception.custom.DuplicateResourceException;
import com.hung.warehouse_management_system.exception.custom.ResourceNotFoundException;
import com.hung.warehouse_management_system.mapper.CategoryMapper;
import com.hung.warehouse_management_system.repository.CategoryRepository;
import com.hung.warehouse_management_system.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryResponse create(CategoryCreateRequest request){
        if(categoryRepository.existsByName(request.getName())){
            throw new DuplicateResourceException("Category already exists!");
        }
        var savedCategory = categoryRepository.save(categoryMapper.toEntity(request));
        return categoryMapper.toResponse(savedCategory);
    }

    @Override
    public List<CategoryResponse> getAll(){
        return categoryMapper.toResponseList(categoryRepository.findAll());
    }

    @Override
    public CategoryResponse getById(Long id){
        var category = categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("category does not exist!"));
        return categoryMapper.toResponse(category);
    }

    @Override
    public CategoryResponse update(Long id, CategoryUpdateRequest request){
        var category = categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("category does not exist!"));
        categoryMapper.updateCategory(request, category);
        category = categoryRepository.save(category);
        return categoryMapper.toResponse(category);
    }

    @Override
    public void delete(Long id){
        if(!categoryRepository.existsById(id)){
            throw new ResourceNotFoundException("category does not exist");
        }
        categoryRepository.deleteById(id);
    }
}
