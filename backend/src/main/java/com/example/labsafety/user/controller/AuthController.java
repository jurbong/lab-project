package com.example.labsafety.user.controller;

import com.example.labsafety.global.response.ApiResponse;
import com.example.labsafety.user.dto.LoginRequest;
import com.example.labsafety.user.dto.LoginResponse;
import com.example.labsafety.user.dto.SignupRequest;
import com.example.labsafety.user.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // 회원가입 신청
    @PostMapping("/signup")
    public ApiResponse<Void> signup(@Valid @RequestBody SignupRequest request) {
        authService.signup(request);
        return ApiResponse.success("회원가입 신청이 완료되었습니다. 관리자 승인 후 로그인할 수 있습니다.");
    }

    // 로그인
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
