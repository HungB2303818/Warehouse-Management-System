package com.hung.warehouse_management_system.dto.dashboard;
import java.math.BigDecimal;

public record DashboardMetricResponse(
    BigDecimal totalStock,
    Long productCount,
    BigDecimal importMonthTotal,
    Long importMonthCount,
    BigDecimal exportMonthTotal,
    Long expiredBatchCount,
    Long expiringBatchCount,
    int expiryThresholdDays
){}
