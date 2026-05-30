package com.example.labsafety.user.dto;

import com.example.labsafety.user.entity.User;
import lombok.Getter;

@Getter
public class UserResponse {

    private final Long id;
    private final String userId;
    private final String name;
    private final String gender;
    private final String department;
    private final String email;
    private final String phone;
    private final String role;
    private final String status;

    public UserResponse(User user) {
        this.id = user.getId();
        this.userId = user.getUserId();
        this.name = user.getName();
        this.gender = user.getGender();
        this.department = user.getDepartment();
        this.email = user.getEmail();
        this.phone = user.getPhone();
        this.role = user.getRole().name();
        this.status = user.getStatus().name();
    }

    public static UserResponse from(User user) {
        return new UserResponse(user);
    }
}
