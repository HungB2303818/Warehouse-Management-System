package com.hung.warehouse_management_system.dto.auth;

import com.hung.warehouse_management_system.dto.user.UserResponse;

public record AuthResponse(String token, UserResponse user) {}