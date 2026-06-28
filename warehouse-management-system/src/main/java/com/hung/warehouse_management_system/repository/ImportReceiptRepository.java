package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Employee;
import com.hung.warehouse_management_system.entity.ImportReceipt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ImportReceiptRepository extends JpaRepository<ImportReceipt, Long> {
    Optional<ImportReceipt> findByEmployeeAndImportId(Employee employee, Long importId);

    List<ImportReceipt> findByEmployee(Employee employee);
}
