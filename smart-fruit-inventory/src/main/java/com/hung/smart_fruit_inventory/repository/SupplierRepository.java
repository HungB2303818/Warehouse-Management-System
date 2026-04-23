package com.hung.smart_fruit_inventory.repository;

import com.hung.smart_fruit_inventory.entity.Supplier;
import com.hung.smart_fruit_inventory.enums.CommonStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    List<Supplier> findByStatus(CommonStatus status);

    List<Supplier> findByEmail(String email);
}
