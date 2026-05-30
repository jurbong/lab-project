package com.example.labsafety.waste.service;

import com.example.labsafety.global.exception.BusinessException;
import com.example.labsafety.global.security.AuthUser;
import com.example.labsafety.laboratory.entity.Laboratory;
import com.example.labsafety.laboratory.repository.LaboratoryRepository;
import com.example.labsafety.laboratory.service.LabAccessService;
import com.example.labsafety.user.entity.User;
import com.example.labsafety.user.repository.UserRepository;
import com.example.labsafety.waste.dto.WasteRegisterRequest;
import com.example.labsafety.waste.dto.WasteResponse;
import com.example.labsafety.waste.entity.Waste;
import com.example.labsafety.waste.repository.WasteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WasteService {

    private final WasteRepository wasteRepository;
    private final LaboratoryRepository laboratoryRepository;
    private final UserRepository userRepository;
    private final LabAccessService labAccessService;

    // 폐기물 등록 (연구실 책임자/소속 사용자만)
    @Transactional
    public Long register(AuthUser authUser, WasteRegisterRequest req) {
        // labId 존재 확인 + 권한 확인
        labAccessService.validateLabMemberOrManager(authUser.getId(), req.getLabId());

        // handlerId 존재 확인
        if (!userRepository.existsById(req.getHandlerId())) {
            throw BusinessException.badRequest("담당자로 지정한 사용자가 존재하지 않습니다.");
        }

        Waste waste = Waste.builder()
                .wasteType(req.getWasteType())
                .quantity(req.getQuantity())
                .unit(req.getUnit())
                .generatedDate(req.getGeneratedDate())
                .storageLocation(req.getStorageLocation())
                .hazardLevel(req.getHazardLevel())
                .labId(req.getLabId())
                .handlerId(req.getHandlerId())
                .build();

        wasteRepository.save(waste);
        return waste.getId();
    }

    @Transactional(readOnly = true)
    public List<WasteResponse> getList() {
        Map<Long, String> labNames = laboratoryRepository.findAll().stream()
                .collect(Collectors.toMap(Laboratory::getId, Laboratory::getLabName));
        Map<Long, String> userNames = userRepository.findAll().stream()
                .collect(Collectors.toMap(User::getId, User::getName));

        return wasteRepository.findAll().stream()
                .map(w -> new WasteResponse(
                        w,
                        labNames.getOrDefault(w.getLabId(), "-"),
                        userNames.getOrDefault(w.getHandlerId(), "-")))
                .toList();
    }

    @Transactional(readOnly = true)
    public WasteResponse getDetail(Long id) {
        Waste w = wasteRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("폐기물을 찾을 수 없습니다."));
        Laboratory lab = labAccessService.getLaboratoryOrThrow(w.getLabId());
        String handlerName = userRepository.findById(w.getHandlerId())
                .map(User::getName).orElse("-");
        return new WasteResponse(w, lab.getLabName(), handlerName);
    }
}
