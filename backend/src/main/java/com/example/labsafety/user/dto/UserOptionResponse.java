package com.example.labsafety.user.dto;

import com.example.labsafety.user.entity.User;
import lombok.Getter;

// 책임자/담당자/소속 사용자 선택용 (id, name, department 만 제공)
@Getter
public class UserOptionResponse {

    private final Long id;
    private final String name;
    private final String department;

    public UserOptionResponse(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.department = user.getDepartment();
    }

    public static UserOptionResponse from(User user) {
        return new UserOptionResponse(user);
    }
}
