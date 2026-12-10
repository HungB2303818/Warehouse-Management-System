package com.hung.warehouse_management_system.dto.product;

import com.hung.warehouse_management_system.enums.Unit;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductCreateRequest {

    @NotBlank
    private String name;

    @Size(max = 500)
    private String imageUrl;

    @Size(max = 255)
    private String imagePublicId;

    @NotNull
    private Unit unit;

    @NotNull
    private Long categoryId;
}
