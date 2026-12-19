package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Batch;
import com.hung.warehouse_management_system.repository.projection.BatchAlertView;
import com.hung.warehouse_management_system.repository.projection.BatchDashboardStatView;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface BatchRepository extends JpaRepository<Batch, Long> {
    @Override
    @EntityGraph(attributePaths = {"product", "importDetail"})
    List<Batch> findAll();

    @Override
    @EntityGraph(attributePaths = {"product", "importDetail"})
    Optional<Batch> findById(Long id);

    @EntityGraph(attributePaths = {"product", "importDetail"})
    List<Batch> findByProduct_ProductId(Long productProductId);

    /**
     * Batches that can still be exported for a product: quantity left and not expired,
     * earliest expiry first (FEFO), ties broken by import date then id.
     * Rows are locked (PESSIMISTIC_WRITE) so concurrent exports cannot over-deduct a batch.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            select b from Batch b
            where b.product.productId = :productId
              and b.remainingQuantity > 0
              and b.expiryDate >= :today
            order by b.expiryDate asc, b.importDate asc, b.id asc
            """)
    List<Batch> findExportableForUpdate(@Param("productId") Long productId,
                                        @Param("today") LocalDate today);

    /** Available (non-expired) stock for the given products. Products without stock are absent. */
    @Query("""
            select b.product.productId as productId, sum(b.remainingQuantity) as quantity
            from Batch b
            where b.product.productId in :productIds
              and b.remainingQuantity > 0
              and b.expiryDate >= :today
            group by b.product.productId
            """)
    List<ProductStockView> sumAvailableByProductIds(@Param("productIds") Collection<Long> productIds,
                                                    @Param("today") LocalDate today);

    /** Available (non-expired) stock for every product that has any. */
    @Query("""
            select b.product.productId as productId, sum(b.remainingQuantity) as quantity
            from Batch b
            where b.remainingQuantity > 0
              and b.expiryDate >= :today
            group by b.product.productId
            """)
    List<ProductStockView> sumAvailableForAllProducts(@Param("today") LocalDate today);

    @Query("""
        SELECT
            COALESCE(SUM(CASE WHEN b.expiryDate >= :today THEN b.remainingQuantity ELSE 0 END), 0) AS totalAvailableStock,
            COALESCE(SUM(CASE WHEN b.expiryDate < :today THEN 1 ELSE 0 END), 0) AS expiredCount,
            COALESCE(SUM(CASE WHEN b.expiryDate >= :today AND b.expiryDate <= :thresholdDate THEN 1 ELSE 0 END), 0) AS expiringSoonCount
        FROM Batch b
        WHERE b.remainingQuantity > 0
    """)
    BatchDashboardStatView getDashboardStats(
      @Param("today") LocalDate today,
      @Param("thresholdDate") LocalDate thresholdDate
    );

    @Query("""
        SELECT
            b.id AS id,
            b.batchNumber AS batchNumber,
            p.productId AS productId,
            p.name AS productName,
            b.remainingQuantity AS remainingQuantity,
            b.expiryDate AS expiryDate
        FROM Batch b
        JOIN b.product p
        WHERE b.remainingQuantity > 0
          AND b.expiryDate <= :thresholdDate
        ORDER BY b.expiryDate ASC, b.id ASC
    """)
    List<BatchAlertView> findBatchAlerts(
        @Param("thresholdDate") LocalDate thresholdDate,
        Pageable pageable
    );
}
