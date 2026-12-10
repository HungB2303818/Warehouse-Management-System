package com.hung.warehouse_management_system.dto.product;

import com.hung.warehouse_management_system.dto.category.CategoryResponse;
import com.hung.warehouse_management_system.enums.ProductStatus;
import com.hung.warehouse_management_system.enums.Unit;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponse {
    private Long productId;
    private String name;
    private String imageUrl;
    private String imagePublicId;
    private BigDecimal stockQuantity;
    private Unit unit;
    private ProductStatus status;
    private CategoryResponse category;
}
