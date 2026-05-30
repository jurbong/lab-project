package com.example.labsafety.user.dto;

import com.example.labsafety.user.entity.UserRole;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ApproveRequest {

    @NotNull(message = "권한은 필수입니다.")
    private UserRole role;
}
