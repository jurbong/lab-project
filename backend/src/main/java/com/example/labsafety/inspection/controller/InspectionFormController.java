package com.example.labsafety.inspection.controller;

import com.example.labsafety.global.response.ApiResponse;
import com.example.labsafety.global.security.AuthUser;
import com.example.labsafety.inspection.dto.InspectionFormRegisterRequest;
import com.example.labsafety.inspection.dto.InspectionFormResponse;
import com.example.labsafety.inspection.service.InspectionFormService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inspection-forms")
@RequiredArgsConstructor
public class InspectionFormController {

    private final InspectionFormService inspectionFormService;

    @GetMapping
    public List<InspectionFormResponse> getList() {
        return inspectionFormService.getList();
    }

    @PostMapping
    public ApiResponse<Long> register(@AuthenticationPrincipal AuthUser authUser,
                                      @Valid @RequestBody InspectionFormRegisterRequest request) {
        Long id = inspectionFormService.register(authUser, request);
        return ApiResponse.success("점검 양식이 등록되었습니다.", id);
    }

    @GetMapping("/{id}")
    public InspectionFormResponse getDetail(@PathVariable("id") Long id) {
        return inspectionFormService.getDetail(id);
    }
}
