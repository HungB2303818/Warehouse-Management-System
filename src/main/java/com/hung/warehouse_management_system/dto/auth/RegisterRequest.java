package com.hung.warehouse_management_system.dto.auth;

import com.hung.warehouse_management_system.enums.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record RegisterRequest(

        @NotBlank
        String username,

        @NotBlank
        String password,

        @Email
        String email,

        @NotBlank
        String fullName,


        String address,
        String phone,
        LocalDate birthDate,
        Gender gender
)
{}