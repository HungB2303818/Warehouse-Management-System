package com.hung.smart_fruit_inventory.dto.category;

import com.hung.smart_fruit_inventory.enums.CommonStatus;
import jakarta.validation.constraints.NotBlank;

public class CategoryUpdateRequest {

    @NotBlank
    private String name;

    private CommonStatus status;
}
