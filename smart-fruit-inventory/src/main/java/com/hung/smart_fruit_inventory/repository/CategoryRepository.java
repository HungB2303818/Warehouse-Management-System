package com.hung.smart_fruit_inventory.repository;

import com.hung.smart_fruit_inventory.entity.Category;
import com.hung.smart_fruit_inventory.enums.CommonStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findCategoriesByStatus(CommonStatus status);
}
