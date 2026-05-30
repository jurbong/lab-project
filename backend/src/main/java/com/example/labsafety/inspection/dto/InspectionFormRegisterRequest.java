package com.example.labsafety.inspection.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class InspectionFormRegisterRequest {

    @NotBlank(message = "점검 양식명은 필수입니다.")
    private String formName;

    @NotBlank(message = "점검 유형은 필수입니다.")
    private String inspectionType;

    @NotBlank(message = "파일 경로는 필수입니다.")
    private String filePath;

    private String description;
}
