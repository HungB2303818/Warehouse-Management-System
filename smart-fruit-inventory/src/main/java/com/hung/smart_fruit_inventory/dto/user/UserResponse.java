package com.hung.smart_fruit_inventory.dto.user;

import com.hung.smart_fruit_inventory.enums.CommonStatus;
import com.hung.smart_fruit_inventory.enums.Role;
import com.hung.smart_fruit_inventory.enums.UserStatus;
import lombok.Data;

@Data
public class UserResponse {
    private Long userId;

    private String username;

    private String email;

    private Role role;

    private UserStatus status;
}
