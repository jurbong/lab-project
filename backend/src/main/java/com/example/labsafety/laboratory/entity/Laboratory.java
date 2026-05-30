package com.example.labsafety.laboratory.entity;

import com.example.labsafety.global.entity.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "laboratories")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Laboratory extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String labName;

    @Column(length = 100)
    private String department;

    @Column(nullable = false)
    private Long managerId;   // 연구실 책임자 (User.id)

    @Column(length = 200)
    private String location;

    @Column(length = 50)
    private String labType;

    @Column(length = 255)
    private String imageUrl;

    @Column(nullable = false)
    private Long createdBy;   // 등록자 (User.id)

    @Builder
    public Laboratory(String labName, String department, Long managerId, String location,
                      String labType, String imageUrl, Long createdBy) {
        this.labName = labName;
        this.department = department;
        this.managerId = managerId;
        this.location = location;
        this.labType = labType;
        this.imageUrl = imageUrl;
        this.createdBy = createdBy;
    }
}
