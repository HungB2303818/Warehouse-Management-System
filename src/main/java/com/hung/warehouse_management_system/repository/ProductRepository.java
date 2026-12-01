package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Category;
import com.hung.warehouse_management_system.entity.Product;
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
}
