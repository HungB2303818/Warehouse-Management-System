package com.hung.warehouse_management_system.repository;

import java.math.BigDecimal;

/** Projection: total available quantity of one product, summed over its batches. */
public interface ProductStockView {
    Long getProductId();

    BigDecimal getQuantity();
}
