package com.hung.smart_fruit_inventory.service;

import com.hung.smart_fruit_inventory.dto.auth.AuthRequest;
import com.hung.smart_fruit_inventory.dto.auth.AuthResponse;
import com.hung.smart_fruit_inventory.dto.auth.RegisterRequest;
import com.hung.smart_fruit_inventory.entity.User;
import com.hung.smart_fruit_inventory.enums.Role;
import com.hung.smart_fruit_inventory.repository.UserRepository;
import com.hung.smart_fruit_inventory.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

//    public AuthResponse register(RegisterRequest request) {
//        var user = User.builder().username(request.username()).password(passwordEncoder.encode(request.password())).role(Role.STAFF).build();
//        repository.save(user);
//        var jwtToken = jwtService.generateToken(user);
//        return new AuthResponse(jwtToken);
//    }

//    public AuthResponse authenticate(AuthRequest request) {
//        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.username(), request.password()));
//        var user = repository.findByUsername(request.username()).orElseThrow();
//        var jwtToken = jwtService.generateToken(user);
//        return new AuthResponse(jwtToken);
//    }
}