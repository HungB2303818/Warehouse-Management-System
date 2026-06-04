package com.hung.smart_fruit_inventory.dto.product;

import com.hung.smart_fruit_inventory.dto.category.CategoryResponse;
import com.hung.smart_fruit_inventory.enums.ProductStatus;
import com.hung.smart_fruit_inventory.enums.Unit;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponse {
    private Long productId;
    private String name;
    private BigDecimal stockQuantity;
    private Unit unit;
    private ProductStatus status;
    private CategoryResponse category;
}
