package com.example.labsafety.chemical.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ChemicalRegisterRequest {

    @NotBlank(message = "화학물질명은 필수입니다.")
    private String chemicalName;

    @NotBlank(message = "보유량은 필수입니다.")
    private String quantity;

    @NotBlank(message = "위험등급은 필수입니다.")
    private String riskLevel;

    @NotBlank(message = "보관위치는 필수입니다.")
    private String storageLocation;

    @NotNull(message = "소속 연구실은 필수입니다.")
    private Long labId;
}
