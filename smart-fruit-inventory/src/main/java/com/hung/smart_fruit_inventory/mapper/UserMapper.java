package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.user.UserCreateRequest;
import com.hung.smart_fruit_inventory.dto.user.UserResponse;
import com.hung.smart_fruit_inventory.dto.user.UserUpdateRequest;
import com.hung.smart_fruit_inventory.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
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
