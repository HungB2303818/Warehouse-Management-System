package com.hung.warehouse_management_system.dto.user;

import com.hung.warehouse_management_system.enums.Role;
import com.hung.warehouse_management_system.enums.UserStatus;
import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class UserUpdateRequest {
    @Email
    private String email;

    private String username;

    private Role role;

    private UserStatus status;
}
