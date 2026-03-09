package com.example.SpringRestHospital.repository;

import com.example.SpringRestHospital.entity.LabTest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabTestRepository extends JpaRepository<LabTest, Long> {

    List<LabTest> findByTestNameContaining(String name);

    boolean existsByTestName(String testName);
}

