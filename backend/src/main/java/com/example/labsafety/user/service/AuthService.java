package com.example.labsafety.user.service;

import com.example.labsafety.global.exception.BusinessException;
import com.example.labsafety.global.security.JwtTokenProvider;
import com.example.labsafety.user.dto.LoginRequest;
import com.example.labsafety.user.dto.LoginResponse;
import com.example.labsafety.user.dto.SignupRequest;
import com.example.labsafety.user.entity.User;
import com.example.labsafety.user.entity.UserRole;
import com.example.labsafety.user.entity.UserStatus;
import com.example.labsafety.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    // 회원가입 신청 (status=PENDING, role=USER)
    @Transactional
    public void signup(SignupRequest request) {
        if (userRepository.existsByUserId(request.getUserId())) {
            throw BusinessException.badRequest("이미 사용 중인 아이디입니다.");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw BusinessException.badRequest("이미 사용 중인 이메일입니다.");
        }

        User user = User.builder()
                .userId(request.getUserId())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .gender(request.getGender())
                .department(request.getDepartment())
                .email(request.getEmail())
                .phone(request.getPhone())
                .role(UserRole.USER)
                .status(UserStatus.PENDING)
                .build();

        userRepository.save(user);
    }

    // 로그인
    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUserId(request.getUserId())
                .orElseThrow(() -> BusinessException.unauthorized("아이디 또는 비밀번호가 올바르지 않습니다."));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw BusinessException.unauthorized("아이디 또는 비밀번호가 올바르지 않습니다.");
        }

        if (user.getStatus() != UserStatus.APPROVED) {
            throw BusinessException.forbidden("승인되지 않은 계정입니다. 관리자 승인 후 로그인할 수 있습니다.");
        }

        String accessToken = jwtTokenProvider.createToken(user.getId(), user.getRole());
        return new LoginResponse(accessToken, user);
    }
}
