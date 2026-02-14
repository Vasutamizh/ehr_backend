package com.project.repositories;


import org.springframework.data.jpa.repository.JpaRepository;

import com.project.models.Patient;


public interface PatientRepository extends JpaRepository<Patient, Long> {
}
