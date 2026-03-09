package com.example.SpringRestHospital.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Entity
@Data
@Table(name = "lab_tests")
public class LabTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Name of the test (CBC, Blood Sugar, MRI, X-Ray, etc.)
    @Column(nullable = false, length = 100)
    private String testName;

    // Category of test (NEW)
    @Column(length = 50)
    private String category; // e.g., Blood Test, Radiology, Urine Test

    // Price of the test
    private double price;

    // Test description (NEW)
    @Column(length = 255)
    private String description;

    // Expected report delivery time (NEW)
    @Column(length = 50)
    private String processingTime; // e.g., "24 hours", "2 hours"

    // Active / Inactive test (NEW)
    private Boolean active = true;

    @OneToMany(mappedBy = "labTest", cascade = CascadeType.ALL)
    private List<TestReport> reports;

    // Audit fields
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt = new Date();
}
