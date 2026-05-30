package com.example.labsafety.laboratory.dto;

import com.example.labsafety.laboratory.entity.Laboratory;
import lombok.Getter;

@Getter
public class LaboratoryListResponse {

    private final Long id;
    private final String labName;
    private final String department;
    private final String location;
    private final String labType;
    private final Long managerId;
    private final String managerName;

    public LaboratoryListResponse(Laboratory lab, String managerName) {
        this.id = lab.getId();
        this.labName = lab.getLabName();
        this.department = lab.getDepartment();
        this.location = lab.getLocation();
        this.labType = lab.getLabType();
        this.managerId = lab.getManagerId();
        this.managerName = managerName;
    }
}
