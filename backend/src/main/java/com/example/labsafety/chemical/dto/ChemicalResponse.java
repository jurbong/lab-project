package com.example.labsafety.chemical.dto;

import com.example.labsafety.chemical.entity.Chemical;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ChemicalResponse {

    private final Long id;
    private final String chemicalName;
    private final String quantity;
    private final String riskLevel;
    private final String storageLocation;
    private final Long labId;
    private final String labName;
    private final Long createdBy;
    private final LocalDateTime createdAt;

    public ChemicalResponse(Chemical c, String labName) {
        this.id = c.getId();
        this.chemicalName = c.getChemicalName();
        this.quantity = c.getQuantity();
        this.riskLevel = c.getRiskLevel();
        this.storageLocation = c.getStorageLocation();
        this.labId = c.getLabId();
        this.labName = labName;
        this.createdBy = c.getCreatedBy();
        this.createdAt = c.getCreatedAt();
    }
}
