package com.example.labsafety.laboratory.repository;

import com.example.labsafety.laboratory.entity.LaboratoryMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LaboratoryMemberRepository extends JpaRepository<LaboratoryMember, Long> {
    List<LaboratoryMember> findByLabId(Long labId);
    boolean existsByLabIdAndUserId(Long labId, Long userId);
}
