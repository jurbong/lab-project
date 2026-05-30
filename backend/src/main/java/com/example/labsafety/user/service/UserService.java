package com.example.labsafety.user.service;

import com.example.labsafety.global.exception.BusinessException;
import com.example.labsafety.global.security.AuthUser;
import com.example.labsafety.user.dto.ApproveRequest;
import com.example.labsafety.user.dto.UserOptionResponse;
import com.example.labsafety.user.dto.UserResponse;
import com.example.labsafety.user.entity.User;
import com.example.labsafety.user.entity.UserStatus;
import com.example.labsafety.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // 전체 사용자 조회 (관리자)
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers(AuthUser authUser) {
        validateAdmin(authUser);
        return userRepository.findAll().stream()
                .map(UserResponse::from)
                .toList();
    }

    // 승인 대기(PENDING) 사용자 조회 (관리자)
    @Transactional(readOnly = true)
    public List<UserResponse> getPendingUsers(AuthUser authUser) {
        validateAdmin(authUser);
        return userRepository.findByStatus(UserStatus.PENDING).stream()
                .map(UserResponse::from)
                .toList();
    }

    // 사용자 상세 조회 (관리자)
    @Transactional(readOnly = true)
    public UserResponse getUser(AuthUser authUser, Long id) {
        validateAdmin(authUser);
        User user = userRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("사용자를 찾을 수 없습니다."));
        return UserResponse.from(user);
    }

    // 사용자 승인 (관리자)
    @Transactional
    public void approveUser(AuthUser authUser, Long id, ApproveRequest request) {
        validateAdmin(authUser);
        User user = userRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("사용자를 찾을 수 없습니다."));
        user.approve(request.getRole());
    }

    // 선택용 사용자 목록 (로그인 사용자 누구나, 승인된 사용자만)
    @Transactional(readOnly = true)
    public List<UserOptionResponse> getUserOptions() {
        return userRepository.findByStatus(UserStatus.APPROVED).stream()
                .map(UserOptionResponse::from)
                .toList();
    }

    private void validateAdmin(AuthUser authUser) {
        if (!authUser.isAdmin()) {
            throw BusinessException.forbidden("관리자만 접근할 수 있습니다.");
        }
    }
}
