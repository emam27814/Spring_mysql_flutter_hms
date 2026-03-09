package com.example.SpringRestHospital.services;

import com.example.SpringRestHospital.entity.LabTest;
import com.example.SpringRestHospital.repository.LabTestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LabTestService {

    private final LabTestRepository labTestRepository;

    public LabTestService(LabTestRepository labTestRepository) {
        this.labTestRepository = labTestRepository;
    }

    public LabTest createLabTest(LabTest labTest) {
        return labTestRepository.save(labTest);
    }

    public LabTest getLabTestById(Long id) {
        return labTestRepository.findById(id).orElse(null);
    }

    public List<LabTest> getAllLabTests() {
        return labTestRepository.findAll();
    }

    public LabTest updateLabTest(Long id, LabTest labTest) {
        Optional<LabTest> existing = labTestRepository.findById(id);
        if (existing.isPresent()) {
            labTest.setId(id);
            return labTestRepository.save(labTest);
        }
        return null;
    }

    public void deleteLabTest(Long id) {
        labTestRepository.deleteById(id);
    }

    // Custom queries
    public List<LabTest> findByTestName(String name) {
        return labTestRepository.findByTestNameContaining(name);
    }

    public boolean existsByTestName(String testName) {
        return labTestRepository.existsByTestName(testName);
    }
}
