package com.hung.warehouse_management_system.service;

import com.hung.warehouse_management_system.dto.auth.AuthRequest;
import com.hung.warehouse_management_system.dto.auth.AuthResponse;
import com.hung.warehouse_management_system.dto.auth.RegisterRequest;


public interface AuthService {
    public AuthResponse register(RegisterRequest request);

    public AuthResponse authenticate(AuthRequest request);
}