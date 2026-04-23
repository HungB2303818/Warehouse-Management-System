package com.hung.smart_fruit_inventory.dto.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CategoryCreateRequest {
    @NotBlank
    private String name;
}
