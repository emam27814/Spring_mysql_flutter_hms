package com.example.SpringRestHospital.controller;

import com.example.SpringRestHospital.entity.LabTest;
import com.example.SpringRestHospital.services.LabTestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lab-tests")
@Tag(name = "LabTest", description = "CRUD operations for Lab Tests")
public class LabTestController {

    private final LabTestService labTestService;

    public LabTestController(LabTestService labTestService) {
        this.labTestService = labTestService;
    }

    @PostMapping
    @Operation(summary = "Create a new lab test")
    public ResponseEntity<LabTest> createLabTest(@RequestBody LabTest labTest) {
        return ResponseEntity.ok(labTestService.createLabTest(labTest));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get lab test by ID")
    public ResponseEntity<LabTest> getLabTest(@PathVariable Long id) {
        LabTest test = labTestService.getLabTestById(id);
        if (test != null) return ResponseEntity.ok(test);
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    @Operation(summary = "Get all lab tests")
    public ResponseEntity<List<LabTest>> getAllLabTests() {
        return ResponseEntity.ok(labTestService.getAllLabTests());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a lab test by ID")
    public ResponseEntity<LabTest> updateLabTest(@PathVariable Long id, @RequestBody LabTest labTest) {
        LabTest updated = labTestService.updateLabTest(id, labTest);
        if (updated != null) return ResponseEntity.ok(updated);
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a lab test by ID")
    public ResponseEntity<Void> deleteLabTest(@PathVariable Long id) {
        labTestService.deleteLabTest(id);
        return ResponseEntity.noContent().build();
    }
}
