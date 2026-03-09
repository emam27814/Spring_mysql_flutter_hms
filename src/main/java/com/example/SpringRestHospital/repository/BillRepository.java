package com.example.SpringRestHospital.repository;

import com.example.SpringRestHospital.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface BillRepository extends JpaRepository<Bill, Long> {

    List<Bill> findByPatientId(Long patientId);

    List<Bill> findByPaymentStatus(String status);

    List<Bill> findByBillDate(Date date);
}
