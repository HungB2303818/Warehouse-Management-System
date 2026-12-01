package com.hung.warehouse_management_system.dto.product;

import com.hung.warehouse_management_system.enums.Unit;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductCreateRequest {

    @NotBlank
    private String name;

    @NotNull
    private Unit unit;

    @NotNull
    private Long categoryId;
}
