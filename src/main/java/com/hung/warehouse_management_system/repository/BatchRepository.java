package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Batch;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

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
}
