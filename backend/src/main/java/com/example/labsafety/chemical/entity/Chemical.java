package com.example.labsafety.chemical.entity;

import com.example.labsafety.global.entity.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "chemicals")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Chemical extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String chemicalName;

    @Column(length = 50)
    private String quantity;        // 예: "2L"

    @Column(length = 20)
    private String riskLevel;

    @Column(length = 100)
    private String storageLocation;

    @Column(nullable = false)
    private Long labId;             // Laboratory.id

    @Column(nullable = false)
    private Long createdBy;         // User.id

    @Builder
    public Chemical(String chemicalName, String quantity, String riskLevel,
                    String storageLocation, Long labId, Long createdBy) {
        this.chemicalName = chemicalName;
        this.quantity = quantity;
        this.riskLevel = riskLevel;
        this.storageLocation = storageLocation;
        this.labId = labId;
        this.createdBy = createdBy;
    }
}
