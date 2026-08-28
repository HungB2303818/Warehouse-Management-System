package com.hung.warehouse_management_system.service.impl;


import com.hung.warehouse_management_system.dto.user.UserCreateRequest;
import com.hung.warehouse_management_system.dto.user.UserResponse;
import com.hung.warehouse_management_system.dto.user.UserUpdateRequest;
import com.hung.warehouse_management_system.entity.User;
import com.hung.warehouse_management_system.enums.UserStatus;
import com.hung.warehouse_management_system.exception.custom.DuplicateResourceException;
import com.hung.warehouse_management_system.exception.custom.ResourceNotFoundException;
import com.hung.warehouse_management_system.mapper.UserMapper;
import com.hung.warehouse_management_system.repository.UserRepository;
import com.hung.warehouse_management_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse create(UserCreateRequest request) {
        if(request == null ) return null;
        if(userRepository.existsUserByUsername(request.getUsername())){
            throw new DuplicateResourceException("User already exists");
        }
        User user = userMapper.toEntity(request);
        user.setStatus(UserStatus.ACTIVE);
        user.setPasswordHash(request.getPasswordHash());
        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse getById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng"));
        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse getByUsername(String username){
        User user = userRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy username"));
        return userMapper.toResponse(user);
    }
    @Override
    public List<UserResponse> getAll() {
        return userMapper.toResponseList(userRepository.findAll());
    }

    @Override
    public UserResponse update(Long id, UserUpdateRequest request) {
        User user = userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found!"));
        userMapper.updateUser(request, user);

        //sau khi update, Hibernate tự thay đổi user không cần findById lại lần nữa
        return userMapper.toResponse(user);
    }

    @Override
    public void delete(Long id) {
        if(!userRepository.existsById(id)){
            throw new RuntimeException("User not found!");
        }
        userRepository.deleteById(id);
    }
}
