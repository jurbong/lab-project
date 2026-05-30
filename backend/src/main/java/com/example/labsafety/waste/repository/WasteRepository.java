package com.example.labsafety.waste.repository;

import com.example.labsafety.waste.entity.Waste;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WasteRepository extends JpaRepository<Waste, Long> {
}
