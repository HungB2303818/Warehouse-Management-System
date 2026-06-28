package com.hung.smart_fruit_inventory.repository;

import com.hung.smart_fruit_inventory.entity.Employee;
import com.hung.smart_fruit_inventory.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findEmployeeByUser(User user);
}
