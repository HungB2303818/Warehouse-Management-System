package com.hung.smart_fruit_inventory.service.impl;

import com.hung.smart_fruit_inventory.dto.auth.AuthRequest;
import com.hung.smart_fruit_inventory.dto.auth.AuthResponse;
import com.hung.smart_fruit_inventory.dto.auth.RegisterRequest;
import com.hung.smart_fruit_inventory.dto.user.UserResponse;
import com.hung.smart_fruit_inventory.entity.Employee;
import com.hung.smart_fruit_inventory.entity.User;
import com.hung.smart_fruit_inventory.enums.Role;
import com.hung.smart_fruit_inventory.enums.UserStatus;
import com.hung.smart_fruit_inventory.exception.custom.DuplicateResourceException;
import com.hung.smart_fruit_inventory.mapper.EmployeeMapper;
import com.hung.smart_fruit_inventory.mapper.UserMapper;
import com.hung.smart_fruit_inventory.repository.EmployeeRepository;
import com.hung.smart_fruit_inventory.repository.UserRepository;
import com.hung.smart_fruit_inventory.security.jwt.JwtService;
import com.hung.smart_fruit_inventory.security.user.UserCustom;
import com.hung.smart_fruit_inventory.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;
    private final EmployeeMapper employeeMapper;
    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if(repository.existsUserByUsername(request.username())){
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

        user = repository.save(user);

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
        UserResponse response = userMapper.toResponse(user);
        var jwtToken = jwtService.generateToken(userCustom, user.getUserId(), user.getRole().name());

        return new AuthResponse(jwtToken,response);
    }
}