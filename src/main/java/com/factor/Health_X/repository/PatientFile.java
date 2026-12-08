package com.factor.Health_X.repository;

import com.factor.Health_X.patient.PatientRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientFile extends JpaRepository<PatientRecord, String> {
}
