package com.hung.smart_fruit_inventory.service;

import com.hung.smart_fruit_inventory.dto.auth.AuthRequest;
import com.hung.smart_fruit_inventory.dto.auth.AuthResponse;
import com.hung.smart_fruit_inventory.dto.auth.RegisterRequest;


public interface AuthService {
    public AuthResponse register(RegisterRequest request);

    public AuthResponse authenticate(AuthRequest request);
}