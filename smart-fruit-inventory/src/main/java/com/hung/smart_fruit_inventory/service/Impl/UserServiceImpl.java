package com.hung.smart_fruit_inventory.service.Impl;


import com.hung.smart_fruit_inventory.dto.user.UserCreateRequest;
import com.hung.smart_fruit_inventory.dto.user.UserResponse;
import com.hung.smart_fruit_inventory.dto.user.UserUpdateRequest;
import com.hung.smart_fruit_inventory.entity.User;
import com.hung.smart_fruit_inventory.enums.UserStatus;
import com.hung.smart_fruit_inventory.exception.custom.DuplicateResourceException;
import com.hung.smart_fruit_inventory.exception.custom.ResourceNotFoundException;
import com.hung.smart_fruit_inventory.mapper.UserMapper;
import com.hung.smart_fruit_inventory.repository.UserRepository;
import com.hung.smart_fruit_inventory.service.UserService;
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
