package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.dto.product.ProductCreateRequest;
import com.hung.warehouse_management_system.dto.product.ProductResponse;
import com.hung.warehouse_management_system.dto.product.ProductUpdateRequest;
import com.hung.warehouse_management_system.entity.Category;
import com.hung.warehouse_management_system.enums.ProductStatus;
import com.hung.warehouse_management_system.exception.custom.DuplicateResourceException;
import com.hung.warehouse_management_system.exception.custom.ResourceNotFoundException;
import com.hung.warehouse_management_system.mapper.ProductMapper;
import com.hung.warehouse_management_system.repository.CategoryRepository;
import com.hung.warehouse_management_system.repository.ProductRepository;
import com.hung.warehouse_management_system.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CategoryRepository categoryRepository;

    @Override
    public ProductResponse create(ProductCreateRequest request){
        if(productRepository.existsByName((request.getName()))){
            throw new DuplicateResourceException("product already exists");
        }

        var product = productMapper.toEntity(request);
        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow(
                () -> new ResourceNotFoundException("category not found")
        );
        product.setCategory(category);
        product.setStatus(ProductStatus.ACTIVE);
        var saved = productRepository.save(product);
        return productMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAll(){
        var list = productRepository.findAllWithCategory();
        return productMapper.toResponseList(list);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getById(Long id){
        var product = productRepository.findByIdWithCategory(id).orElseThrow(()-> new ResourceNotFoundException("Can't find product"));
        return productMapper.toResponse(product);
    }

    @Override
    @Transactional
    public ProductResponse update(Long id, ProductUpdateRequest request){
        var product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Can't find product"));
        productMapper.updateProduct(request, product);

        //hibernate dirty checking nên không cần save nữa
        return productMapper.toResponse(product);
    }

    @Override
    public void delete(Long id){
        if(!productRepository.existsById(id)){
            throw new ResourceNotFoundException("Can't find product");
        }
        productRepository.deleteById(id);
    }
}
