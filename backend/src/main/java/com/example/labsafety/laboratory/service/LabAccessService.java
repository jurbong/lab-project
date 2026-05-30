package com.example.labsafety.laboratory.service;

import com.example.labsafety.global.exception.BusinessException;
import com.example.labsafety.laboratory.entity.Laboratory;
import com.example.labsafety.laboratory.repository.LaboratoryMemberRepository;
import com.example.labsafety.laboratory.repository.LaboratoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// 화학물질/폐기물 등록 권한(책임자 또는 소속 사용자) 확인 공통 서비스
@Service
@RequiredArgsConstructor
public class LabAccessService {

    private final LaboratoryRepository laboratoryRepository;
    private final LaboratoryMemberRepository laboratoryMemberRepository;

    public Laboratory getLaboratoryOrThrow(Long labId) {
        return laboratoryRepository.findById(labId)
                .orElseThrow(() -> BusinessException.notFound("연구실을 찾을 수 없습니다. id=" + labId));
    }

    // 해당 연구실의 책임자 또는 소속 사용자인지 검증 (아니면 예외)
    public void validateLabMemberOrManager(Long userId, Long labId) {
        Laboratory lab = getLaboratoryOrThrow(labId);
        boolean isManager = lab.getManagerId() != null && lab.getManagerId().equals(userId);
        boolean isMember = laboratoryMemberRepository.existsByLabIdAndUserId(labId, userId);
        if (!isManager && !isMember) {
            throw BusinessException.forbidden("해당 연구실의 책임자 또는 소속 사용자만 등록할 수 있습니다.");
        }
    }
}
