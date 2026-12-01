package com.hung.warehouse_management_system.dto.employee;

import com.hung.warehouse_management_system.enums.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeResponse {
    private Long employeeId;
    private String fullName;
    private String address;
    private String phone;
    private LocalDate birthDate;
    private Gender gender;
}
