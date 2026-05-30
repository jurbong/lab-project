package com.example.labsafety.inspection.entity;

import com.example.labsafety.global.entity.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "inspection_forms")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class InspectionForm extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String formName;

    @Column(length = 50)
    private String inspectionType;

    @Column(length = 255)
    private String filePath;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Long createdBy;   // User.id

    @Builder
    public InspectionForm(String formName, String inspectionType, String filePath,
                          String description, Long createdBy) {
        this.formName = formName;
        this.inspectionType = inspectionType;
        this.filePath = filePath;
        this.description = description;
        this.createdBy = createdBy;
    }
}
