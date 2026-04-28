package com.hung.smart_fruit_inventory.repository;

import com.hung.smart_fruit_inventory.entity.User;
import com.hung.smart_fruit_inventory.enums.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findUserByEmail(String email);
    List<User> findUserByStatus(UserStatus status);
}
