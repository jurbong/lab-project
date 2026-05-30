package com.example.labsafety.chemical.controller;

import com.example.labsafety.chemical.dto.ChemicalRegisterRequest;
import com.example.labsafety.chemical.dto.ChemicalResponse;
import com.example.labsafety.chemical.service.ChemicalService;
import com.example.labsafety.global.response.ApiResponse;
import com.example.labsafety.global.security.AuthUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chemicals")
@RequiredArgsConstructor
public class ChemicalController {

    private final ChemicalService chemicalService;

    @GetMapping
    public List<ChemicalResponse> getList() {
        return chemicalService.getList();
    }

    @PostMapping
    public ApiResponse<Long> register(@AuthenticationPrincipal AuthUser authUser,
                                      @Valid @RequestBody ChemicalRegisterRequest request) {
        Long id = chemicalService.register(authUser, request);
        return ApiResponse.success("화학물질이 등록되었습니다.", id);
    }

    @GetMapping("/{id}")
    public ChemicalResponse getDetail(@PathVariable("id") Long id) {
        return chemicalService.getDetail(id);
    }
}
