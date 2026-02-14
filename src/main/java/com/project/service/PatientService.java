package com.project.service;

import org.springframework.stereotype.Service;

import com.project.models.Patient;
import com.project.repositories.PatientRepository;

import java.util.List;


@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient addPatient(String name) {
        Patient patient = new Patient();
        patient.setName(name);
        return patientRepository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
}

