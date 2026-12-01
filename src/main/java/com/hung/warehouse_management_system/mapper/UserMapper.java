package com.hung.warehouse_management_system.mapper;

import com.hung.warehouse_management_system.dto.user.UserCreateRequest;
import com.hung.warehouse_management_system.dto.user.UserResponse;
import com.hung.warehouse_management_system.dto.user.UserUpdateRequest;
import com.hung.warehouse_management_system.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface UserMapper {
    User toEntity(UserCreateRequest request);
    UserResponse toResponse(User user);
    List<UserResponse> toResponseList(List<User> userList);
    void updateUser(UserUpdateRequest request, @MappingTarget User user);
}
