package com.hung.warehouse_management_system.dto.user;

import com.hung.warehouse_management_system.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserCreateRequest {

    @NotBlank
    private String username;

    @Email
    private String email;

    @NotBlank
    private String passwordHash;

    private Role role;
}
