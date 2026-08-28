package com.hung.warehouse_management_system.service;

import com.hung.warehouse_management_system.dto.user.UserCreateRequest;
import com.hung.warehouse_management_system.dto.user.UserResponse;
import com.hung.warehouse_management_system.dto.user.UserUpdateRequest;

import java.util.List;


public interface UserService {
    UserResponse create(UserCreateRequest request);
    UserResponse getById(Long id);
    UserResponse getByUsername(String username);
    List<UserResponse> getAll();
    UserResponse update(Long id, UserUpdateRequest request);
    void delete(Long id);
}
