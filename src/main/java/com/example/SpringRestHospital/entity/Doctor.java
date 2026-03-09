package com.example.SpringRestHospital.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.Date;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "doctors")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, length = 100)
    private String specialization;

    @Column(nullable = false, unique = true, length = 50)
    private String licenseNumber;

    @Column(length = 20)
    private String phone;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(length = 100)
    private String userName;

    private Integer experienceYears;

    private Double consultationFee;

    @Column(length = 20)
    private String availabilityStatus; // AVAILABLE, ON_LEAVE, BUSY

    @Column(length = 100)
    private String qualification;

    @Column(length = 100)
    private String registrationNumber;

    @Column(length = 100)
    private String shiftTiming;

    @Column(length = 100)
    private String consultationType;

    @Column(length = 255)
    private String bio;

    @Column(length = 500)
    private String photo;

    @ManyToOne
    @JoinColumn(name = "department_id")
    @JsonIgnoreProperties("doctors")
    private Department department;

    @OneToMany(mappedBy = "doctor")
    @JsonIgnoreProperties("doctor")
    private List<Appointment> appointments;

    @OneToMany(mappedBy = "doctor")
    @JsonIgnoreProperties("doctor")
    private List<Prescription> prescriptions;

    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt = new Date();
}
