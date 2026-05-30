package com.example.labsafety.chemical.repository;

import com.example.labsafety.chemical.entity.Chemical;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChemicalRepository extends JpaRepository<Chemical, Long> {
}
