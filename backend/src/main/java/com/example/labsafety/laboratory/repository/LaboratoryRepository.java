package com.example.labsafety.laboratory.repository;

import com.example.labsafety.laboratory.entity.Laboratory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaboratoryRepository extends JpaRepository<Laboratory, Long> {
    boolean existsByLabName(String labName);
}
