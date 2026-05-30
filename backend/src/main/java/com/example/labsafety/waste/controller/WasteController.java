package com.example.labsafety.waste.controller;

import com.example.labsafety.global.response.ApiResponse;
import com.example.labsafety.global.security.AuthUser;
import com.example.labsafety.waste.dto.WasteRegisterRequest;
import com.example.labsafety.waste.dto.WasteResponse;
import com.example.labsafety.waste.service.WasteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wastes")
@RequiredArgsConstructor
public class WasteController {

    private final WasteService wasteService;

    @GetMapping
    public List<WasteResponse> getList() {
        return wasteService.getList();
    }

    @PostMapping
    public ApiResponse<Long> register(@AuthenticationPrincipal AuthUser authUser,
                                      @Valid @RequestBody WasteRegisterRequest request) {
        Long id = wasteService.register(authUser, request);
        return ApiResponse.success("폐기물이 등록되었습니다.", id);
    }

    @GetMapping("/{id}")
    public WasteResponse getDetail(@PathVariable("id") Long id) {
        return wasteService.getDetail(id);
    }
}
