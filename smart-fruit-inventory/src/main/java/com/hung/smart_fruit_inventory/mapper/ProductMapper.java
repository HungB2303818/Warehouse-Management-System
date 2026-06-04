package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.category.CategoryResponse;
import com.hung.smart_fruit_inventory.dto.product.ProductCreateRequest;
import com.hung.smart_fruit_inventory.dto.product.ProductResponse;
import com.hung.smart_fruit_inventory.dto.product.ProductUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Product;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {CategoryMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ProductMapper {

    @Mapping(target = "category", ignore = true)
    Product toEntity(ProductCreateRequest request);

    ProductResponse toResponse(Product product);

    void updateProduct(ProductUpdateRequest request,
                       @MappingTarget Product product);

    List<ProductResponse> toResponseList(List<Product> products);
}
