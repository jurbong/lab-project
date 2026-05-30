package com.example.labsafety.education.entity;

import com.example.labsafety.global.entity.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "education_videos")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EducationVideo extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 150)
    private String title;

    @Column(length = 50)
    private String educationType;

    @Column(length = 255)
    private String filePath;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Long createdBy;   // User.id

    @Builder
    public EducationVideo(String title, String educationType, String filePath,
                          String description, Long createdBy) {
        this.title = title;
        this.educationType = educationType;
        this.filePath = filePath;
        this.description = description;
        this.createdBy = createdBy;
    }
}
