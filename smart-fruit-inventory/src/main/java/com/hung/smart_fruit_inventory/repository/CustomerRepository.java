package com.hung.smart_fruit_inventory.repository;

import com.hung.smart_fruit_inventory.entity.Customer;
import com.hung.smart_fruit_inventory.enums.CommonStatus;
import com.hung.smart_fruit_inventory.enums.CustomerType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByContactPerson(String contactPerson);

    List<Customer> findByStatus(CommonStatus status);

    List<Customer> findByCustomerType(CustomerType customerType);

    boolean existsByEmail(String email);
}
