package com.example.labsafety.waste.dto;

import com.example.labsafety.waste.entity.Waste;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class WasteResponse {

    private final Long id;
    private final String wasteType;
    private final Integer quantity;
    private final String unit;
    private final LocalDate generatedDate;
    private final String storageLocation;
    private final String hazardLevel;
    private final Long labId;
    private final String labName;
    private final Long handlerId;
    private final String handlerName;

    public WasteResponse(Waste w, String labName, String handlerName) {
        this.id = w.getId();
        this.wasteType = w.getWasteType();
        this.quantity = w.getQuantity();
        this.unit = w.getUnit();
        this.generatedDate = w.getGeneratedDate();
        this.storageLocation = w.getStorageLocation();
        this.hazardLevel = w.getHazardLevel();
        this.labId = w.getLabId();
        this.labName = labName;
        this.handlerId = w.getHandlerId();
        this.handlerName = handlerName;
    }
}
