package com.hung.smart_fruit_inventory.dto.product;

import com.hung.smart_fruit_inventory.entity.Category;
import com.hung.smart_fruit_inventory.enums.Unit;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductCreateRequest {

    @NotBlank
    private String name;

    @NotNull
    @PositiveOrZero
    private BigDecimal stockQuantity;

    @NotNull
    private Unit unit;

    @NotNull
    private Long categoryId;
}
