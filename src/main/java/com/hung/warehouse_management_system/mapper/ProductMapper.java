package com.hung.warehouse_management_system.mapper;

import com.hung.warehouse_management_system.dto.product.ProductCreateRequest;
import com.hung.warehouse_management_system.dto.product.ProductResponse;
import com.hung.warehouse_management_system.dto.product.ProductUpdateRequest;
import com.hung.warehouse_management_system.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {CategoryMapper.class},
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ProductMapper {

    @Mapping(target = "category", ignore = true)
    Product toEntity(ProductCreateRequest request);

    // stockQuantity is derived from batches by ProductService, not stored on Product
    @Mapping(target = "stockQuantity", ignore = true)
    ProductResponse toResponse(Product product);

    @Mapping(target = "imageUrl", ignore = true)
    @Mapping(target = "imagePublicId", ignore = true)
    void updateProduct(ProductUpdateRequest request,
                       @MappingTarget Product product);

    List<ProductResponse> toResponseList(List<Product> products);
}
