package com.hung.smart_fruit_inventory.controller;

import com.hung.smart_fruit_inventory.dto.auth.AuthRequest;
import com.hung.smart_fruit_inventory.dto.auth.AuthResponse;
import com.hung.smart_fruit_inventory.dto.auth.RegisterRequest;
import com.hung.smart_fruit_inventory.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(service.register(request));
    }

    @PostMapping("/authenticate")
    public ResponseEntity<AuthResponse> authenticate(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(service.authenticate(request));
    }
}