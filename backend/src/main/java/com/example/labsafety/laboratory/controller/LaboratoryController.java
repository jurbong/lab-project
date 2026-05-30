package com.example.labsafety.laboratory.controller;

import com.example.labsafety.global.response.ApiResponse;
import com.example.labsafety.global.security.AuthUser;
import com.example.labsafety.laboratory.dto.LaboratoryDetailResponse;
import com.example.labsafety.laboratory.dto.LaboratoryListResponse;
import com.example.labsafety.laboratory.dto.LaboratoryRegisterRequest;
import com.example.labsafety.laboratory.service.LaboratoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/laboratories")
@RequiredArgsConstructor
public class LaboratoryController {

    private final LaboratoryService laboratoryService;

    // 연구실 목록 조회 (로그인 사용자)
    @GetMapping
    public List<LaboratoryListResponse> getList() {
        return laboratoryService.getList();
    }

    // 연구실 등록 (로그인 사용자)
    @PostMapping
    public ApiResponse<Long> register(@AuthenticationPrincipal AuthUser authUser,
                                      @Valid @RequestBody LaboratoryRegisterRequest request) {
        Long id = laboratoryService.register(authUser, request);
        return ApiResponse.success("연구실이 등록되었습니다.", id);
    }

    // 연구실 상세 조회 (권한 확인)
    @GetMapping("/{id}")
    public LaboratoryDetailResponse getDetail(@AuthenticationPrincipal AuthUser authUser,
                                              @PathVariable("id") Long id) {
        return laboratoryService.getDetail(authUser, id);
    }
}
