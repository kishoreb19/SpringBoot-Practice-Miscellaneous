package com.example.HospitalManagementApplication;

import com.example.HospitalManagementApplication.entity.Patient;
import com.example.HospitalManagementApplication.repository.PatientRepository;
import com.example.HospitalManagementApplication.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){
        List<Patient> patients = patientRepository.findAll();
        patients.forEach(patient -> System.out.println(patient));
    }
}
