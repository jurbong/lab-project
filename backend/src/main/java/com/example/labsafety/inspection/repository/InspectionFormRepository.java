package com.example.labsafety.inspection.repository;

import com.example.labsafety.inspection.entity.InspectionForm;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InspectionFormRepository extends JpaRepository<InspectionForm, Long> {
    boolean existsByFormName(String formName);
}
