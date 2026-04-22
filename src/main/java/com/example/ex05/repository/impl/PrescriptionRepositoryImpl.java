package com.example.ex05.repository.impl;

import com.example.ex05.entity.Prescription;
import com.example.ex05.repository.PrescriptionRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PrescriptionRepositoryImpl implements PrescriptionRepository {

    @PersistenceContext
    private EntityManager entityManager;

    private Session getSession() {
        return entityManager.unwrap(Session.class);
    }

    @Override
    public List<Prescription> findAll() {
        return getSession().createQuery("FROM Prescription", Prescription.class).list();
    }

    @Override
    public List<Prescription> findByPatientCode(String patientCode) {
        String hql = "FROM Prescription p WHERE p.patientCode LIKE :code";
        return getSession().createQuery(hql, Prescription.class)
                .setParameter("code", "%" + patientCode + "%")
                .list();
    }

    @Override
    public void save(Prescription prescription) {
        getSession().persist(prescription);
    }
}