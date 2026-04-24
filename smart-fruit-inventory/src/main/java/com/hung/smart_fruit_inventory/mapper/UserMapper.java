package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.user.UserCreateRequest;
import com.hung.smart_fruit_inventory.dto.user.UserResponse;
import com.hung.smart_fruit_inventory.dto.user.UserUpdateRequest;
import com.hung.smart_fruit_inventory.entity.User;

public class UserMapper {
    public User toEntity(UserCreateRequest request){
        if(request == null) return null;

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());

        return user;
    }

    public UserResponse toResponse(User user){
        if(user == null) return null;

        UserResponse response = new UserResponse();
        response.setUserId(user.getUserId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setStatus(user.getStatus());

        return response;
    }

    public void updateUser(UserUpdateRequest request, User user){
        if(request == null || user == null) return;

        user.setUsername(request.getUsername());
        user.setRole(request.getRole());
        user.setEmail(request.getEmail());
        user.setStatus(request.getStatus());

    }
}
