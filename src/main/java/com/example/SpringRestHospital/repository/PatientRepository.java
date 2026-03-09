package com.example.SpringRestHospital.repository;

import com.example.SpringRestHospital.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    List<Patient> findByFullNameContaining(String name);

    List<Patient> findByPhone(String phone);

    boolean existsByEmail(String email);

    java.util.Optional<Patient> findByEmail(String email);
}
