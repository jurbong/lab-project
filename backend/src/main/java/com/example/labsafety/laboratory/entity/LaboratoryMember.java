package com.example.labsafety.laboratory.entity;

import com.example.labsafety.global.entity.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "laboratory_members")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class LaboratoryMember extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long labId;    // Laboratory.id

    @Column(nullable = false)
    private Long userId;   // User.id

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private LabMemberRole memberRole;

    @Builder
    public LaboratoryMember(Long labId, Long userId, LabMemberRole memberRole) {
        this.labId = labId;
        this.userId = userId;
        this.memberRole = memberRole;
    }
}
