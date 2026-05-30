package com.example.labsafety.user.controller;

import com.example.labsafety.global.response.ApiResponse;
import com.example.labsafety.global.security.AuthUser;
import com.example.labsafety.user.dto.ApproveRequest;
import com.example.labsafety.user.dto.UserOptionResponse;
import com.example.labsafety.user.dto.UserResponse;
import com.example.labsafety.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 전체 사용자 조회 (관리자)
    @GetMapping
    public List<UserResponse> getAllUsers(@AuthenticationPrincipal AuthUser authUser) {
        return userService.getAllUsers(authUser);
    }

    // 승인 대기 사용자 조회 (관리자)
    @GetMapping("/pending")
    public List<UserResponse> getPendingUsers(@AuthenticationPrincipal AuthUser authUser) {
        return userService.getPendingUsers(authUser);
    }

    // 선택용 사용자 목록 (로그인 사용자 누구나)
    @GetMapping("/options")
    public List<UserOptionResponse> getUserOptions() {
        return userService.getUserOptions();
    }

    // 사용자 상세 조회 (관리자)
    @GetMapping("/{id}")
    public UserResponse getUser(@AuthenticationPrincipal AuthUser authUser,
                                @PathVariable("id") Long id) {
        return userService.getUser(authUser, id);
    }

    // 사용자 승인 (관리자)
    @PostMapping("/{id}/approve")
    public ApiResponse<Void> approveUser(@AuthenticationPrincipal AuthUser authUser,
                                         @PathVariable("id") Long id,
                                         @Valid @RequestBody ApproveRequest request) {
        userService.approveUser(authUser, id, request);
        return ApiResponse.success("사용자 승인이 완료되었습니다.");
    }
}
