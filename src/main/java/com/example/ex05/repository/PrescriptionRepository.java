package com.example.ex05.repository;
import com.example.ex05.entity.Prescription;
import java.util.List;

public interface PrescriptionRepository {
    List<Prescription> findAll();
    List<Prescription> findByPatientCode(String patientCode);
    void save(Prescription prescription);
}