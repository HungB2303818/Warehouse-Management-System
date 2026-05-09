package com.hung.smart_fruit_inventory.service;

import com.hung.smart_fruit_inventory.dto.auth.AuthRequest;
import com.hung.smart_fruit_inventory.dto.auth.AuthResponse;
import com.hung.smart_fruit_inventory.dto.auth.RegisterRequest;
import com.hung.smart_fruit_inventory.dto.user.UserResponse;
import com.hung.smart_fruit_inventory.entity.User;
import com.hung.smart_fruit_inventory.enums.Role;
import com.hung.smart_fruit_inventory.enums.UserStatus;
import com.hung.smart_fruit_inventory.exception.custom.DuplicateResourceException;
import com.hung.smart_fruit_inventory.mapper.UserMapper;
import com.hung.smart_fruit_inventory.repository.UserRepository;
import com.hung.smart_fruit_inventory.security.jwt.JwtService;
import com.hung.smart_fruit_inventory.security.user.UserCustom;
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
    private final UserMapper mapper;
    private final UserRepository userRepository;

    public AuthResponse register(RegisterRequest request) {
        //0. Kiểm tra username đã tồn tại
        if(repository.existsUserByUsername(request.username())){
            throw new DuplicateResourceException("Username đã tồn tại");
        }

        // 1. Tạo Entity và lưu vào DB
        var user = User.builder().username(request.username()).email(request.email()).passwordHash(passwordEncoder.encode(request.password())).role(Role.STAFF).status(UserStatus.ACTIVE).build();
        repository.save(user);

        // 2. Chuyển đổi từ Entity sang UserCustom
        UserCustom userCustom = new UserCustom(user);
        UserResponse response = mapper.toResponse(user);

        // 3. Tạo token từ UserCustom
        var jwtToken = jwtService.generateToken(userCustom, user.getUserId(), user.getRole().name());

        return new AuthResponse(jwtToken, response);
    }

    public AuthResponse authenticate(AuthRequest request) {
        // 1. Xác thực thông qua AuthenticationManager
        // Manager sẽ tự động gọi UserDetailsService.loadUserByUsername()
        // và trả về đối tượng UserCustom để so khớp mật khẩu.
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        // 2. Tìm User từ Database
        var user = repository.findByUsername(request.username()).orElseThrow();

        // 3. Bọc User vào UserCustom
        UserCustom userCustom = new UserCustom(user);
        UserResponse response = mapper.toResponse(user);
        var jwtToken = jwtService.generateToken(userCustom, user.getUserId(), user.getRole().name());

        return new AuthResponse(jwtToken,response);
    }
}