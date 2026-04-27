package com.hung.smart_fruit_inventory.dto.employee;

import com.hung.smart_fruit_inventory.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
