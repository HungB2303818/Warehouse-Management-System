package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Batch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface BatchRepository extends JpaRepository<Batch, Long> {
    List<Batch> findByProduct_ProductId(Long productProductId);

    List<Batch> findByProduct_ProductIdAndRemainingQuantityGreaterThanOrderByExpiryDateAsc(Long productId, BigDecimal remainingQuantityIsGreaterThan);
}
