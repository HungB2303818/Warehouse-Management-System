package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.dto.auth.AuthRequest;
import com.hung.warehouse_management_system.dto.auth.AuthResponse;
import com.hung.warehouse_management_system.dto.auth.RegisterRequest;
import com.hung.warehouse_management_system.dto.user.UserResponse;
import com.hung.warehouse_management_system.entity.Employee;
import com.hung.warehouse_management_system.entity.User;
import com.hung.warehouse_management_system.enums.Role;
import com.hung.warehouse_management_system.enums.UserStatus;
import com.hung.warehouse_management_system.exception.custom.DuplicateResourceException;
import com.hung.warehouse_management_system.mapper.EmployeeMapper;
import com.hung.warehouse_management_system.mapper.UserMapper;
import com.hung.warehouse_management_system.repository.EmployeeRepository;
import com.hung.warehouse_management_system.repository.UserRepository;
import com.hung.warehouse_management_system.security.jwt.JwtService;
import com.hung.warehouse_management_system.security.user.UserCustom;
import com.hung.warehouse_management_system.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;
    private final EmployeeMapper employeeMapper;
    private final EmployeeRepository employeeRepository;

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if(userRepository.existsUserByUsername(request.username())){
            throw new DuplicateResourceException("Username đã tồn tại");
        }

        // 1. Tạo Entity và lưu vào DB
        var user = User.builder()
                .username(request.username())
                .email(request.email())
                .passwordHash(passwordEncoder.encode(request.password()))
                .role(Role.STAFF)
                .status(UserStatus.ACTIVE)
                .build();

        user = userRepository.save(user);

        var employee = Employee.builder()
                .fullName(request.fullName())
                .address(request.address())
                .phone(request.phone())
                .birthDate(request.birthDate())
                .gender(request.gender())
                .user(user)
                .build();

        employeeRepository.save(employee);

        //2. Đồng bộ data cho employee và user
        user.setEmployee(employee);

        UserCustom userCustom = new UserCustom(user);
        UserResponse response = userMapper.toResponse(user);

        // 3. Tạo token từ UserCustom
        var jwtToken = jwtService.generateToken(userCustom, user.getUserId(), user.getRole().name());

        return new AuthResponse(jwtToken, response);
    }

    @Override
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
        var user = userRepository.findByUsername(request.username()).orElseThrow();

        // 3. Bọc User vào UserCustom
        UserCustom userCustom = new UserCustom(user);
        UserResponse response = userMapper.toResponse(user);
        var jwtToken = jwtService.generateToken(userCustom, user.getUserId(), user.getRole().name());

        return new AuthResponse(jwtToken,response);
    }
}