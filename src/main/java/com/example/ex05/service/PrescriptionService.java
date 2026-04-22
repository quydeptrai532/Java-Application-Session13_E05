package com.example.ex05.service;
import com.example.ex05.entity.Prescription;
import java.util.List;

public interface PrescriptionService {
    List<Prescription> getAllPrescriptions();
    List<Prescription> searchByPatientCode(String code);
    void createPrescription(Prescription prescription) throws Exception;
}