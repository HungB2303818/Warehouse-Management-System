package com.hung.smart_fruit_inventory.dto.product;

import com.hung.smart_fruit_inventory.enums.Unit;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductUpdateRequest {

    private String name;
    private Unit unit;
    private BigDecimal stockQuantity;
    private Long categoryId;

}
