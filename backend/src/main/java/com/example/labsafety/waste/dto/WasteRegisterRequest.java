package com.example.labsafety.waste.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
public class WasteRegisterRequest {

    @NotBlank(message = "폐기물 종류는 필수입니다.")
    private String wasteType;

    @NotNull(message = "수량은 필수입니다.")
    private Integer quantity;

    @NotBlank(message = "단위는 필수입니다.")
    private String unit;

    @NotNull(message = "발생일은 필수입니다.")
    private LocalDate generatedDate;

    @NotBlank(message = "보관위치는 필수입니다.")
    private String storageLocation;

    @NotBlank(message = "유해성 등급은 필수입니다.")
    private String hazardLevel;

    @NotNull(message = "발생 연구실은 필수입니다.")
    private Long labId;

    @NotNull(message = "담당자는 필수입니다.")
    private Long handlerId;
}
