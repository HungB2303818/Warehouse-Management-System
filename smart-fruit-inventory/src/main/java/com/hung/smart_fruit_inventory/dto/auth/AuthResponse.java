package com.hung.smart_fruit_inventory.dto.auth;

import com.hung.smart_fruit_inventory.dto.user.UserResponse;

public record AuthResponse(String token, UserResponse user) {}