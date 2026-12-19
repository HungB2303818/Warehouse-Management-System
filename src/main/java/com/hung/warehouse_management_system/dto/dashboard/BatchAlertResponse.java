package com.hung.warehouse_management_system.dto.dashboard;
import java.math.BigDecimal;
import java.time.LocalDate;

public record BatchAlertResponse(
    Long id,
    String batchNumber,
    Long productId,
    String productName,
    BigDecimal remainingQuantity,
    LocalDate expiryDate,
    Long daysLeft
){}
