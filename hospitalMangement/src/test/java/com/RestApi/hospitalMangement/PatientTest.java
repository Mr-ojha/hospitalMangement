package com.RestApi.hospitalMangement;

import com.RestApi.hospitalMangement.entity.Patient;
import com.RestApi.hospitalMangement.repository.PatientRepository;
import com.RestApi.hospitalMangement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientService patientService;

    @Autowired
    private  PatientRepository patientRepository;

    @Test
    public void testPatientRepository(){

        List<Patient> patientList = patientRepository.findAll();
        System.out.println(patientList);
    }

    @Test
    public void testPatientTransactions(){
        Patient patient = patientService.getPatientById(1L);
        System.out.println(patient);
    }
}
