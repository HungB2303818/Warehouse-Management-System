package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Category;
import com.hung.warehouse_management_system.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(Category category);

    boolean existsByName(String name);
}
