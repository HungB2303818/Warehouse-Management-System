package com.hung.warehouse_management_system.repository.projection;
import java.math.BigDecimal;
import java.time.LocalDate;

public interface BatchAlertView {
    Long getId();
    String getBatchNumber();
    Long getProductId();
    String getProductName();
    BigDecimal getRemainingQuantity();
    LocalDate getExpiryDate();
}
