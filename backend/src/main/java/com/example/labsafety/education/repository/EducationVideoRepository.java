package com.example.labsafety.education.repository;

import com.example.labsafety.education.entity.EducationVideo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EducationVideoRepository extends JpaRepository<EducationVideo, Long> {
    boolean existsByTitle(String title);
}
