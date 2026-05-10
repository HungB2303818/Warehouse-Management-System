package com.hung.smart_fruit_inventory.dto.auth;

import com.hung.smart_fruit_inventory.enums.Gender;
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