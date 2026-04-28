package com.hung.smart_fruit_inventory.service;

import com.hung.smart_fruit_inventory.dto.user.UserCreateRequest;
import com.hung.smart_fruit_inventory.dto.user.UserResponse;
import com.hung.smart_fruit_inventory.dto.user.UserUpdateRequest;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {
    UserResponse create(UserCreateRequest request);
    UserResponse getById(Long id);
    List<UserResponse> getAll();
    UserResponse update(Long id, UserUpdateRequest request);
    void delete(Long id);
}
