package com.RestApi.hospitalMangement.repository;

import com.RestApi.hospitalMangement.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
//sanjaysingh
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
}
