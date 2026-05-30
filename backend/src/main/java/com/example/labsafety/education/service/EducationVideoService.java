package com.example.labsafety.education.service;

import com.example.labsafety.education.dto.EducationVideoRegisterRequest;
import com.example.labsafety.education.dto.EducationVideoResponse;
import com.example.labsafety.education.entity.EducationVideo;
import com.example.labsafety.education.repository.EducationVideoRepository;
import com.example.labsafety.global.exception.BusinessException;
import com.example.labsafety.global.security.AuthUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EducationVideoService {

    private final EducationVideoRepository educationVideoRepository;

    // 안전교육 동영상 등록 (관리자만)
    @Transactional
    public Long register(AuthUser authUser, EducationVideoRegisterRequest req) {
        if (!authUser.isAdmin()) {
            throw BusinessException.forbidden("관리자만 교육 동영상을 등록할 수 있습니다.");
        }
        if (educationVideoRepository.existsByTitle(req.getTitle())) {
            throw BusinessException.badRequest("이미 등록된 교육 동영상 제목입니다.");
        }

        EducationVideo video = EducationVideo.builder()
                .title(req.getTitle())
                .educationType(req.getEducationType())
                .filePath(req.getFilePath())
                .description(req.getDescription())
                .createdBy(authUser.getId())
                .build();

        educationVideoRepository.save(video);
        return video.getId();
    }

    @Transactional(readOnly = true)
    public List<EducationVideoResponse> getList() {
        return educationVideoRepository.findAll().stream()
                .map(EducationVideoResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public EducationVideoResponse getDetail(Long id) {
        EducationVideo video = educationVideoRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("교육 동영상을 찾을 수 없습니다."));
        return EducationVideoResponse.from(video);
    }
}
