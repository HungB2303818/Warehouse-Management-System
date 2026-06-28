package com.hung.warehouse_management_system.repository;

import com.hung.warehouse_management_system.entity.Employee;
import com.hung.warehouse_management_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findEmployeeByUser(User user);
}
