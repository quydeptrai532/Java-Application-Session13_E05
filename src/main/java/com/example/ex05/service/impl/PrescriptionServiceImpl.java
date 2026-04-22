package com.example.ex05.service.impl;

import com.example.ex05.entity.Prescription;
import com.example.ex05.entity.PrescriptionDetail;
import com.example.ex05.repository.PrescriptionRepository;
import com.example.ex05.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PrescriptionServiceImpl implements PrescriptionService {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Override
    public List<Prescription> getAllPrescriptions() {
        return prescriptionRepository.findAll();
    }

    @Override
    public List<Prescription> searchByPatientCode(String code) {
        return prescriptionRepository.findByPatientCode(code);
    }

    @Override
    public void createPrescription(Prescription prescription) throws Exception {
        // Logic kiểm tra số lượng thuốc không được âm
        for (PrescriptionDetail detail : prescription.getDetails()) {
            if (detail.getQuantity() <= 0) {
                throw new Exception("Số lượng thuốc phải lớn hơn 0");
            }
            // Đồng bộ liên kết 2 chiều
            detail.setPrescription(prescription);
        }
        prescriptionRepository.save(prescription);
    }
}