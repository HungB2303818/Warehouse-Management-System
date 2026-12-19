package com.hung.warehouse_management_system.repository.projection;
import java.math.BigDecimal;

public interface BatchDashboardStatView {
    BigDecimal getTotalAvailableStock();
    long getExpiryCount();
    long getExpiringSoonCount();
}
