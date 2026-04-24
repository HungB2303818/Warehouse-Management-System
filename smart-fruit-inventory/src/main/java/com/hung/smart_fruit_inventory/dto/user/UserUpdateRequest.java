package com.hung.smart_fruit_inventory.dto.user;

import com.hung.smart_fruit_inventory.enums.CommonStatus;
import com.hung.smart_fruit_inventory.enums.Role;
import com.hung.smart_fruit_inventory.enums.UserStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserUpdateRequest {
    @Email
    private String email;

    @NotBlank
    private String username;

    @NotNull
    private Role role;

    @NotNull
    private UserStatus status;
}
