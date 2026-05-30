package com.example.labsafety.global.config;

import com.example.labsafety.user.entity.User;
import com.example.labsafety.user.entity.UserRole;
import com.example.labsafety.user.entity.UserStatus;
import com.example.labsafety.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// 최초 실행 시 관리자 계정이 없으면 생성 (개발용)
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByUserId("admin")) {
            User admin = User.builder()
                    .userId("admin")
                    .password(passwordEncoder.encode("admin1234"))
                    .name("시스템관리자")
                    .gender("기타")
                    .department("안전관리부서")
                    .email("admin@labsafety.com")
                    .phone("010-0000-0000")
                    .role(UserRole.SYSTEM_ADMIN)
                    .status(UserStatus.APPROVED)
                    .build();
            userRepository.save(admin);
        }
    }
}
