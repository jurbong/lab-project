package com.example.labsafety.education.dto;

import com.example.labsafety.education.entity.EducationVideo;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class EducationVideoResponse {

    private final Long id;
    private final String title;
    private final String educationType;
    private final String filePath;
    private final String description;
    private final Long createdBy;
    private final LocalDateTime createdAt;

    public EducationVideoResponse(EducationVideo v) {
        this.id = v.getId();
        this.title = v.getTitle();
        this.educationType = v.getEducationType();
        this.filePath = v.getFilePath();
        this.description = v.getDescription();
        this.createdBy = v.getCreatedBy();
        this.createdAt = v.getCreatedAt();
    }

    public static EducationVideoResponse from(EducationVideo v) {
        return new EducationVideoResponse(v);
    }
}
