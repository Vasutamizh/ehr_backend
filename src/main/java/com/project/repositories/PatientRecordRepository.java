package com.project.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.models.PatientRecord;

public interface PatientRecordRepository extends JpaRepository<PatientRecord, Long> {
}
