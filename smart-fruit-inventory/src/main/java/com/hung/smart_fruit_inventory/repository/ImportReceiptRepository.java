package com.hung.smart_fruit_inventory.repository;

import com.hung.smart_fruit_inventory.entity.Employee;
import com.hung.smart_fruit_inventory.entity.ImportReceipt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ImportReceiptRepository extends JpaRepository<ImportReceipt, Long> {
    Optional<ImportReceipt> findByEmployeeAndImportId(Employee employee, Long importId);

    List<ImportReceipt> findByEmployee(Employee employee);
}
