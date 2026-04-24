package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.category.CategoryResponse;
import com.hung.smart_fruit_inventory.dto.product.ProductCreateRequest;
import com.hung.smart_fruit_inventory.dto.product.ProductResponse;
import com.hung.smart_fruit_inventory.dto.product.ProductUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductMapper {

    private final CategoryMapper categoryMapper;

    public Product toEntity(ProductCreateRequest request){
        if(request == null) return null;
        Product product = new Product();
        product.setName(request.getName());
        product.setUnit(request.getUnit());
        product.setStockQuantity(request.getStockQuantity());

        return product;
    }

    public ProductResponse toResponse(Product product){
        if(product == null) return null;

        ProductResponse response = new ProductResponse();
        response.setId(product.getProductId());
        response.setName(product.getName());
        response.setStockQuantity(product.getStockQuantity());
        response.setUnit(product.getUnit());
        response.setStatus(product.getStatus());
        if(product.getCategory() != null){
            response.setCategory(
                    categoryMapper.toResponse(product.getCategory())
            );
        }
        return response;
    }

    public void updateProduct(ProductUpdateRequest request, Product product){
        if(request == null  || product == null) return;

        product.setName(request.getName());
        product.setUnit(request.getUnit());
        product.setStockQuantity(request.getStockQuantity());
    }
}
