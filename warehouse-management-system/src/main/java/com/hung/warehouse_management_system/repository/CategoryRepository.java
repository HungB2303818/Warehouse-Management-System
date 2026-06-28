package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>{
    Boolean existsByName(String name);
}
