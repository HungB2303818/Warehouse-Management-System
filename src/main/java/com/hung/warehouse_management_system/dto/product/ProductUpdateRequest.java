package com.hung.warehouse_management_system.dto.product;

import com.hung.warehouse_management_system.enums.Unit;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductUpdateRequest {

    private String name;
    @Size(max = 500)
    private String imageUrl;
    @Size(max = 255)
    private String imagePublicId;
    private Unit unit;
    private Long categoryId;

}
