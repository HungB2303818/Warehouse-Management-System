package com.hung.warehouse_management_system.dto.dashboard;
import com.hung.warehouse_management_system.enums.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RecentTransactionResponse(
    Long id,
    String code,
    TransactionType type,
    String partnerName,
    String employeeName,
    BigDecimal totalAmount,
    LocalDateTime createdAt
){}
