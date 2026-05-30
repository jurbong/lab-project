package com.example.labsafety.education.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class EducationVideoRegisterRequest {

    @NotBlank(message = "교육 동영상 제목은 필수입니다.")
    private String title;

    @NotBlank(message = "교육 분류는 필수입니다.")
    private String educationType;

    @NotBlank(message = "동영상 파일 경로는 필수입니다.")
    private String filePath;

    private String description;
}
