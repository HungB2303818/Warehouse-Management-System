package com.hung.smart_fruit_inventory.service.impl;

import com.hung.smart_fruit_inventory.dto.product.ProductCreateRequest;
import com.hung.smart_fruit_inventory.dto.product.ProductResponse;
import com.hung.smart_fruit_inventory.dto.product.ProductUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Product;
import com.hung.smart_fruit_inventory.exception.custom.DuplicateResourceException;
import com.hung.smart_fruit_inventory.exception.custom.ResourceNotFoundException;
import com.hung.smart_fruit_inventory.mapper.ProductMapper;
import com.hung.smart_fruit_inventory.repository.ProductRepository;
import com.hung.smart_fruit_inventory.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponse create(ProductCreateRequest request){
        if(productRepository.existsByName((request.getName()))){
            throw new DuplicateResourceException("product already exists");
        }
        var product = productMapper.toEntity(request);
        var saved = productRepository.save(product);
        return productMapper.toResponse(saved);
    }

    @Override
    public List<ProductResponse> getAll(){
        var list = productRepository.findAll();
        return productMapper.toResponseList(list);
    }

    @Override
    public ProductResponse getById(Long id){
        var product = productRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Can't find product"));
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
