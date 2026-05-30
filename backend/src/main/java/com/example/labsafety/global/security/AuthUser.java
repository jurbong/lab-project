package com.example.labsafety.global.security;

import com.example.labsafety.user.entity.UserRole;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class AuthUser {

    private final Long id;        // User의 PK (DB 고유 번호)
    private final UserRole role;  // 사용자 권한

    // 관리자 여부 (점검양식/교육영상 등록, 사용자관리에서 사용)
    public boolean isAdmin() {
        return role == UserRole.SYSTEM_ADMIN || role == UserRole.LAB_ADMIN;
    }
}
