package com.example.labsafety.user.entity;

import com.example.labsafety.global.entity.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "users")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String userId;       // 로그인 아이디

    @Column(nullable = false)
    private String password;     // BCrypt 암호화 저장

    @Column(nullable = false, length = 50)
    private String name;

    @Column(length = 10)
    private String gender;

    @Column(length = 100)
    private String department;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(length = 20)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserRole role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserStatus status;

    @Builder
    public User(String userId, String password, String name, String gender,
                String department, String email, String phone,
                UserRole role, UserStatus status) {
        this.userId = userId;
        this.password = password;
        this.name = name;
        this.gender = gender;
        this.department = department;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.status = status;
    }

    // 승인: 권한 설정 + 상태 APPROVED
    public void approve(UserRole role) {
        this.role = role;
        this.status = UserStatus.APPROVED;
    }
}
