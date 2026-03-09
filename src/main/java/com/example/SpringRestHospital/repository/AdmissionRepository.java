package com.example.SpringRestHospital.repository;

import com.example.SpringRestHospital.entity.Admission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdmissionRepository extends JpaRepository<Admission, Long> {

    List<Admission> findByPatientId(Long patientId);

    List<Admission> findByRoomId(Long roomId);

    List<Admission> findByStatus(String status);
}

