package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Category;
import com.hung.warehouse_management_system.entity.Product;
import com.hung.warehouse_management_system.enums.ProductStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(Category category);

    boolean existsByName(String name);

    @Query("select p from Product p left join fetch p.category")
    List<Product> findAllWithCategory();

    @Query("select p from Product p left join fetch p.category where p.productId = :id")
    Optional<Product> findByIdWithCategory(@Param("id") Long id);

    /**
     * Paged search by product or category name (case-insensitive), optional status,
     * and optional category id. {@code keyword} must not be null (pass "" for no filter).
     */
    @Query(value = """
            select p from Product p left join fetch p.category c
            where (lower(p.name) like lower(concat('%', :keyword, '%'))
                   or lower(c.name) like lower(concat('%', :keyword, '%')))
              and (:status is null or p.status = :status)
              and (:categoryId is null or c.categoryId = :categoryId)
            """,
            countQuery = """
            select count(p) from Product p left join p.category c
            where (lower(p.name) like lower(concat('%', :keyword, '%'))
                   or lower(c.name) like lower(concat('%', :keyword, '%')))
              and (:status is null or p.status = :status)
              and (:categoryId is null or c.categoryId = :categoryId)
            """)
    Page<Product> search(@Param("keyword") String keyword,
                         @Param("status") ProductStatus status,
                         @Param("categoryId") Long categoryId,
                         Pageable pageable);
}
