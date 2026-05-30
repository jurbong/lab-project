package com.example.labsafety.waste.entity;

import com.example.labsafety.global.entity.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Getter
@Table(name = "wastes")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Waste extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String wasteType;

    private Integer quantity;

    @Column(length = 20)
    private String unit;

    private LocalDate generatedDate;

    @Column(length = 100)
    private String storageLocation;

    @Column(length = 20)
    private String hazardLevel;

    @Column(nullable = false)
    private Long labId;        // Laboratory.id

    @Column(nullable = false)
    private Long handlerId;    // User.id

    @Builder
    public Waste(String wasteType, Integer quantity, String unit, LocalDate generatedDate,
                 String storageLocation, String hazardLevel, Long labId, Long handlerId) {
        this.wasteType = wasteType;
        this.quantity = quantity;
        this.unit = unit;
        this.generatedDate = generatedDate;
        this.storageLocation = storageLocation;
        this.hazardLevel = hazardLevel;
        this.labId = labId;
        this.handlerId = handlerId;
    }
}
