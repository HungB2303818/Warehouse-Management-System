package com.hung.warehouse_management_system.dto.user;

import com.hung.warehouse_management_system.enums.Role;
import com.hung.warehouse_management_system.enums.UserStatus;
import lombok.Data;

@Data
public class UserResponse {
    private Long userId;
    private String username;
    private String email;
    private Role role;
    private UserStatus status;

}
