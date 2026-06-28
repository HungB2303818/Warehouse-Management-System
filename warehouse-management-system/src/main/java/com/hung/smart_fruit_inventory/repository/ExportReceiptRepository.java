package com.hung.smart_fruit_inventory.repository;

import com.hung.smart_fruit_inventory.entity.Customer;
import com.hung.smart_fruit_inventory.entity.Employee;
import com.hung.smart_fruit_inventory.entity.ExportReceipt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ExportReceiptRepository extends JpaRepository<ExportReceipt, Long> {
    Optional<ExportReceipt> findByEmployee(Employee employee);

    Optional<ExportReceipt> findByCustomer(Customer customer);
}
