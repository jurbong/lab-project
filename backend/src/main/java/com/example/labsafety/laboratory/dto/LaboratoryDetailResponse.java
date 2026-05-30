package com.example.labsafety.laboratory.dto;

import com.example.labsafety.laboratory.entity.Laboratory;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
public class LaboratoryDetailResponse {

    private final Long id;
    private final String labName;
    private final String department;
    private final String location;
    private final String labType;
    private final String imageUrl;
    private final Long managerId;
    private final String managerName;
    private final List<MemberInfo> members;

    public LaboratoryDetailResponse(Laboratory lab, String managerName, List<MemberInfo> members) {
        this.id = lab.getId();
        this.labName = lab.getLabName();
        this.department = lab.getDepartment();
        this.location = lab.getLocation();
        this.labType = lab.getLabType();
        this.imageUrl = lab.getImageUrl();
        this.managerId = lab.getManagerId();
        this.managerName = managerName;
        this.members = members;
    }

    @Getter
    @AllArgsConstructor
    public static class MemberInfo {
        private final Long userId;
        private final String name;
        private final String department;
        private final String memberRole;
    }
}
