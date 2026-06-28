package com.hung.smart_fruit_inventory.repository;

import com.hung.smart_fruit_inventory.entity.Batch;
import com.hung.smart_fruit_inventory.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface BatchRepository extends JpaRepository<Batch, Long> {
    List<Batch> findByProduct_ProductId(Long productProductId);

    List<Batch> findByProduct_ProductIdAndRemainingQuantityGreaterThanOrderByExpiryDateAsc(Long productId, BigDecimal remainingQuantityIsGreaterThan);
}
