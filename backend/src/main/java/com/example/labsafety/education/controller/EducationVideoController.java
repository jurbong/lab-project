package com.example.labsafety.education.controller;

import com.example.labsafety.education.dto.EducationVideoRegisterRequest;
import com.example.labsafety.education.dto.EducationVideoResponse;
import com.example.labsafety.education.service.EducationVideoService;
import com.example.labsafety.global.response.ApiResponse;
import com.example.labsafety.global.security.AuthUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/education-videos")
@RequiredArgsConstructor
public class EducationVideoController {

    private final EducationVideoService educationVideoService;

    @GetMapping
    public List<EducationVideoResponse> getList() {
        return educationVideoService.getList();
    }

    @PostMapping
    public ApiResponse<Long> register(@AuthenticationPrincipal AuthUser authUser,
                                      @Valid @RequestBody EducationVideoRegisterRequest request) {
        Long id = educationVideoService.register(authUser, request);
        return ApiResponse.success("교육 동영상이 등록되었습니다.", id);
    }

    @GetMapping("/{id}")
    public EducationVideoResponse getDetail(@PathVariable("id") Long id) {
        return educationVideoService.getDetail(id);
    }
}
