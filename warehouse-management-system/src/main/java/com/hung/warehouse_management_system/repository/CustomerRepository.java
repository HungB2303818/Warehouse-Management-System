package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Customer;
import com.hung.warehouse_management_system.enums.CommonStatus;
import com.hung.warehouse_management_system.enums.CustomerType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByContactPerson(String contactPerson);

    List<Customer> findByStatus(CommonStatus status);

    List<Customer> findByCustomerType(CustomerType customerType);

    boolean existsByEmail(String email);
}
