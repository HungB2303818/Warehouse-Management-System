package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Supplier;
import com.hung.warehouse_management_system.enums.CommonStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    List<Supplier> findByStatus(CommonStatus status);

    List<Supplier> findByEmail(String email);
}
