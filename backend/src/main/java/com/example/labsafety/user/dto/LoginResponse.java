package com.example.labsafety.user.dto;

import com.example.labsafety.user.entity.User;
import lombok.Getter;

@Getter
public class LoginResponse {

    private final String accessToken;
    private final Long userId;   // User의 DB 고유 번호(id)
    private final String name;
    private final String role;

    public LoginResponse(String accessToken, User user) {
        this.accessToken = accessToken;
        this.userId = user.getId();
        this.name = user.getName();
        this.role = user.getRole().name();
    }
}
