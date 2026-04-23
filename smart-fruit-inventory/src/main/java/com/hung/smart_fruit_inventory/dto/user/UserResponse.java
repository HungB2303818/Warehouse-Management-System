package com.hung.smart_fruit_inventory.dto.user;

import com.hung.smart_fruit_inventory.enums.CommonStatus;
import com.hung.smart_fruit_inventory.enums.Role;

public class UserResponse {
    private Long userId;

    private String username;

    private String email;

    private Role role;

    private CommonStatus commonStatus;
}
