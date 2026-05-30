package com.example.labsafety.inspection.dto;

import com.example.labsafety.inspection.entity.InspectionForm;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class InspectionFormResponse {

    private final Long id;
    private final String formName;
    private final String inspectionType;
    private final String filePath;
    private final String description;
    private final Long createdBy;
    private final LocalDateTime createdAt;

    public InspectionFormResponse(InspectionForm f) {
        this.id = f.getId();
        this.formName = f.getFormName();
        this.inspectionType = f.getInspectionType();
        this.filePath = f.getFilePath();
        this.description = f.getDescription();
        this.createdBy = f.getCreatedBy();
        this.createdAt = f.getCreatedAt();
    }

    public static InspectionFormResponse from(InspectionForm f) {
        return new InspectionFormResponse(f);
    }
}
