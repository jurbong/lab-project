package com.example.labsafety.inspection.service;

import com.example.labsafety.global.exception.BusinessException;
import com.example.labsafety.global.security.AuthUser;
import com.example.labsafety.inspection.dto.InspectionFormRegisterRequest;
import com.example.labsafety.inspection.dto.InspectionFormResponse;
import com.example.labsafety.inspection.entity.InspectionForm;
import com.example.labsafety.inspection.repository.InspectionFormRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InspectionFormService {

    private final InspectionFormRepository inspectionFormRepository;

    // 점검 양식 등록 (관리자만)
    @Transactional
    public Long register(AuthUser authUser, InspectionFormRegisterRequest req) {
        if (!authUser.isAdmin()) {
            throw BusinessException.forbidden("관리자만 점검 양식을 등록할 수 있습니다.");
        }
        if (inspectionFormRepository.existsByFormName(req.getFormName())) {
            throw BusinessException.badRequest("이미 등록된 점검 양식명입니다.");
        }

        InspectionForm form = InspectionForm.builder()
                .formName(req.getFormName())
                .inspectionType(req.getInspectionType())
                .filePath(req.getFilePath())
                .description(req.getDescription())
                .createdBy(authUser.getId())
                .build();

        inspectionFormRepository.save(form);
        return form.getId();
    }

    @Transactional(readOnly = true)
    public List<InspectionFormResponse> getList() {
        return inspectionFormRepository.findAll().stream()
                .map(InspectionFormResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public InspectionFormResponse getDetail(Long id) {
        InspectionForm form = inspectionFormRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("점검 양식을 찾을 수 없습니다."));
        return InspectionFormResponse.from(form);
    }
}
