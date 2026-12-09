package com.hung.warehouse_management_system.dto.product;

import com.hung.warehouse_management_system.enums.Unit;
import lombok.Data;

@Data
public class ProductUpdateRequest {

    private String name;
    private Unit unit;
    private Long categoryId;

}
