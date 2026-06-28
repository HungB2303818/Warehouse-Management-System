package com.hung.smart_fruit_inventory.dto.employee;

import com.hung.smart_fruit_inventory.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeCreateRequest {

    @NotBlank
    private String fullName;

    @NotBlank
    private String address;

    @NotBlank
    private String phone;

    @NotNull
    private LocalDate birthDate;

    @NotNull
    private Gender gender;
}
