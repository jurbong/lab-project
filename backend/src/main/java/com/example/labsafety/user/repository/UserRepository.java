package com.example.labsafety.user.repository;

import com.example.labsafety.user.entity.User;
import com.example.labsafety.user.entity.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUserId(String userId);

    boolean existsByUserId(String userId);

    boolean existsByEmail(String email);

    List<User> findByStatus(UserStatus status);
}
