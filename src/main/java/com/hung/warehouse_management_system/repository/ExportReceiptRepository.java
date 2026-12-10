package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Customer;
import com.hung.warehouse_management_system.entity.Employee;
import com.hung.warehouse_management_system.entity.ExportReceipt;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExportReceiptRepository extends JpaRepository<ExportReceipt, Long> {
    @Override
    @EntityGraph(attributePaths = {"employee", "customer", "details", "details.product"})
    List<ExportReceipt> findAll();

    Optional<ExportReceipt> findByEmployee(Employee employee);

    Optional<ExportReceipt> findByCustomer(Customer customer);
}
