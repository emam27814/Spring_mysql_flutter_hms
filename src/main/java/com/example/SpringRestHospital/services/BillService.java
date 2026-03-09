package com.example.SpringRestHospital.services;

import com.example.SpringRestHospital.entity.Bill;
import com.example.SpringRestHospital.repository.BillRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class BillService {

    private final BillRepository billRepository;

    public BillService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    public Bill createBill(Bill bill) {
        return billRepository.save(bill);
    }

    public Bill getBillById(Long id) {
        return billRepository.findById(id).orElse(null);
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Bill updateBill(Long id, Bill bill) {
        Optional<Bill> existing = billRepository.findById(id);
        if (existing.isPresent()) {
            bill.setId(id);
            return billRepository.save(bill);
        }
        return null;
    }

    public void deleteBill(Long id) {
        billRepository.deleteById(id);
    }

    // Custom queries
    public List<Bill> findByPatientId(Long patientId) {
        return billRepository.findByPatientId(patientId);
    }

    public List<Bill> findByPaymentStatus(String status) {
        return billRepository.findByPaymentStatus(status);
    }

    public List<Bill> findByBillDate(Date date) {
        return billRepository.findByBillDate(date);
    }
}

