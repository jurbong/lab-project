package com.example.labsafety.laboratory.service;

import com.example.labsafety.global.exception.BusinessException;
import com.example.labsafety.global.security.AuthUser;
import com.example.labsafety.laboratory.dto.LaboratoryDetailResponse;
import com.example.labsafety.laboratory.dto.LaboratoryListResponse;
import com.example.labsafety.laboratory.dto.LaboratoryRegisterRequest;
import com.example.labsafety.laboratory.entity.LabMemberRole;
import com.example.labsafety.laboratory.entity.Laboratory;
import com.example.labsafety.laboratory.entity.LaboratoryMember;
import com.example.labsafety.laboratory.repository.LaboratoryMemberRepository;
import com.example.labsafety.laboratory.repository.LaboratoryRepository;
import com.example.labsafety.user.entity.User;
import com.example.labsafety.user.entity.UserRole;
import com.example.labsafety.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LaboratoryService {

    private final LaboratoryRepository laboratoryRepository;
    private final LaboratoryMemberRepository laboratoryMemberRepository;
    private final UserRepository userRepository;

    // 연구실 등록 (+ 책임자/소속 사용자 LaboratoryMember 저장)
    @Transactional
    public Long register(AuthUser authUser, LaboratoryRegisterRequest req) {
        if (laboratoryRepository.existsByLabName(req.getLabName())) {
            throw BusinessException.badRequest("이미 등록된 연구실명입니다.");
        }
        if (!userRepository.existsById(req.getManagerId())) {
            throw BusinessException.badRequest("책임자로 지정한 사용자가 존재하지 않습니다.");
        }

        List<Long> memberIds = (req.getMemberIds() == null) ? List.of() : req.getMemberIds();
        for (Long uid : memberIds) {
            if (!userRepository.existsById(uid)) {
                throw BusinessException.badRequest("소속 사용자 중 존재하지 않는 사용자가 있습니다. id=" + uid);
            }
        }

        Laboratory lab = Laboratory.builder()
                .labName(req.getLabName())
                .department(req.getDepartment())
                .managerId(req.getManagerId())
                .location(req.getLocation())
                .labType(req.getLabType())
                .imageUrl(req.getImageUrl())
                .createdBy(authUser.getId())
                .build();
        laboratoryRepository.save(lab);

        // 책임자 등록
        laboratoryMemberRepository.save(LaboratoryMember.builder()
                .labId(lab.getId())
                .userId(req.getManagerId())
                .memberRole(LabMemberRole.LAB_MANAGER)
                .build());

        // 소속 사용자 등록 (책임자와 중복되면 제외)
        for (Long uid : memberIds) {
            if (uid.equals(req.getManagerId())) continue;
            laboratoryMemberRepository.save(LaboratoryMember.builder()
                    .labId(lab.getId())
                    .userId(uid)
                    .memberRole(LabMemberRole.LAB_MEMBER)
                    .build());
        }

        return lab.getId();
    }

    // 연구실 목록 조회
    @Transactional(readOnly = true)
    public List<LaboratoryListResponse> getList() {
        Map<Long, String> userNames = userRepository.findAll().stream()
                .collect(Collectors.toMap(User::getId, User::getName));

        return laboratoryRepository.findAll().stream()
                .map(lab -> new LaboratoryListResponse(lab, userNames.getOrDefault(lab.getManagerId(), "-")))
                .toList();
    }

    // 연구실 상세 조회 (권한 확인)
    @Transactional(readOnly = true)
    public LaboratoryDetailResponse getDetail(AuthUser authUser, Long id) {
        Laboratory lab = laboratoryRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound("연구실을 찾을 수 없습니다."));

        validateDetailAccess(authUser, lab);

        Map<Long, User> userMap = userRepository.findAll().stream()
                .collect(Collectors.toMap(User::getId, Function.identity()));

        String managerName = userMap.containsKey(lab.getManagerId())
                ? userMap.get(lab.getManagerId()).getName() : "-";

        List<LaboratoryDetailResponse.MemberInfo> members = new ArrayList<>();
        for (LaboratoryMember m : laboratoryMemberRepository.findByLabId(lab.getId())) {
            User u = userMap.get(m.getUserId());
            members.add(new LaboratoryDetailResponse.MemberInfo(
                    m.getUserId(),
                    u != null ? u.getName() : "-",
                    u != null ? u.getDepartment() : "-",
                    m.getMemberRole().name()
            ));
        }

        return new LaboratoryDetailResponse(lab, managerName, members);
    }

    // 상세 조회 권한 검증
    private void validateDetailAccess(AuthUser authUser, Laboratory lab) {
        UserRole role = authUser.getRole();

        if (role == UserRole.SYSTEM_ADMIN || role == UserRole.LAB_ADMIN) {
            return;
        }
        if (role == UserRole.GROUP_ADMIN) {
            User me = userRepository.findById(authUser.getId())
                    .orElseThrow(() -> BusinessException.notFound("사용자를 찾을 수 없습니다."));
            if (lab.getDepartment() != null && lab.getDepartment().equals(me.getDepartment())) {
                return;
            }
            throw BusinessException.forbidden("본인 담당 학과/부서의 연구실만 조회할 수 있습니다.");
        }
        if (role == UserRole.LAB_MANAGER) {
            if (lab.getManagerId() != null && lab.getManagerId().equals(authUser.getId())) {
                return;
            }
            throw BusinessException.forbidden("본인이 책임자인 연구실만 조회할 수 있습니다.");
        }
        if (role == UserRole.LAB_MEMBER) {
            if (laboratoryMemberRepository.existsByLabIdAndUserId(lab.getId(), authUser.getId())) {
                return;
            }
            throw BusinessException.forbidden("본인이 소속된 연구실만 조회할 수 있습니다.");
        }
        throw BusinessException.forbidden("연구실 상세 조회 권한이 없습니다.");
    }
}
