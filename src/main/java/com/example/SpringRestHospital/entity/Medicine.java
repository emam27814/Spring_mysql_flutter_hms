package com.example.SpringRestHospital.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "medicines")
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Medicine name
    @Column(nullable = false, length = 100)
    private String name;

    // Strength (e.g., 500mg, 5ml) — NEW
    @Column(length = 50)
    private String strength;

    // Quantity given per prescription or available in stock
    private int quantity;

    // Dosage instructions (before food / after food, etc.)
    @Column(length = 100)
    private String dosage;

    // Frequency (NEW) — e.g., "Twice a day", "Once daily"
    @Column(length = 50)
    private String frequency;

    // Duration (NEW) — e.g., "5 days"
    @Column(length = 50)
    private String duration;

    // Expiry date (NEW)
    @Temporal(TemporalType.DATE)
    private Date expiryDate;

    // Batch number (NEW)
    @Column(length = 50)
    private String batchNumber;

    // Price per unit (NEW)
    private Double price;

    // Relationship to prescription
    @ManyToOne
    @JoinColumn(name = "prescription_id")
    private Prescription prescription;

    // Audit fields
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt = new Date();
}
