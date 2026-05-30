package com.example.labsafety.chemical.service;

import com.example.labsafety.chemical.dto.ChemicalRegisterRequest;
import com.example.labsafety.chemical.dto.ChemicalResponse;
import com.example.labsafety.chemical.entity.Chemical;
import com.example.labsafety.chemical.repository.ChemicalRepository;
import com.example.labsafety.global.exception.BusinessException;
import com.example.labsafety.global.security.AuthUser;
import com.example.labsafety.laboratory.entity.Laboratory;
import com.example.labsafety.laboratory.repository.LaboratoryRepository;
import com.example.labsafety.laboratory.service.LabAccessService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChemicalService {

    private final ChemicalRepository chemicalRepository;
    private final LaboratoryRepository laboratoryRepository;
    private final LabAccessService labAccessService;

    // 화학물질 등록 (연구실 책임자/소속 사용자만)
    @Transactional
    public Long register(AuthUser authUser, ChemicalRegisterRequest req) {
        // labId 존재 확인 + 권한 확인
        labAccessService.validateLabMemberOrManager(authUser.getId(), req.getLabId());

        Chemical chemical = Chemical.builder()
                .chemicalName(req.getChemicalName())
                .quantity(req.getQuantity())
                .riskLevel(req.getRiskLevel())
                .storageLocation(req.getStorageLocation())
                .labId(req.getLabId())
                .createdBy(authUser.getId())
                .build();

        chemicalRepository.save(chemical);
        return chemical.getId();
    }

    @Transactional(readOnly = true)
    public List<ChemicalResponse> getList() {
        Map<Long, String> labNames = laboratoryRepository.findAll().stream()
                .collect(Collectors.toMap(Laboratory::getId, Laboratory::getLabName));

        return chemicalRepository.findAll().stream()
                .map(c -> new ChemicalResponse(c, labNames.getOrDefault(c.getLabId(), "-")))
                .toList();
    }

    @Transactional(readOnly = true)
    public ChemicalResponse getDetail(Long id) {
        Chemical c = chemicalRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("화학물질을 찾을 수 없습니다."));
        Laboratory lab = labAccessService.getLaboratoryOrThrow(c.getLabId());
        return new ChemicalResponse(c, lab.getLabName());
    }
}
