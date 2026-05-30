package com.example.labsafety.laboratory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
public class LaboratoryRegisterRequest {

    @NotBlank(message = "연구실명은 필수입니다.")
    private String labName;

    @NotBlank(message = "학과/부서는 필수입니다.")
    private String department;

    @NotNull(message = "책임자는 필수입니다.")
    private Long managerId;

    @NotBlank(message = "연구실 위치는 필수입니다.")
    private String location;

    @NotBlank(message = "연구실 유형은 필수입니다.")
    private String labType;

    private String imageUrl;

    private List<Long> memberIds;  // 소속 사용자 (없으면 빈 배열/null)
}
