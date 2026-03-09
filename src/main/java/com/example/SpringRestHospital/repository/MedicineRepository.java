package com.example.SpringRestHospital.repository;

import com.example.SpringRestHospital.entity.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {

    List<Medicine> findByPrescriptionId(Long prescriptionId);
}

