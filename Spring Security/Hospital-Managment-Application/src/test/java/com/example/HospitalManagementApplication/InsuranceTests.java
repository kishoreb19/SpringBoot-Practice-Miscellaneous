package com.example.HospitalManagementApplication;

import com.example.HospitalManagementApplication.entity.Appointment;
import com.example.HospitalManagementApplication.entity.Insurance;
import com.example.HospitalManagementApplication.entity.Patient;
import com.example.HospitalManagementApplication.service.AppointmentService;
import com.example.HospitalManagementApplication.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance(){
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030,12,12))
                .build();

        Patient patient = insuranceService.assignInsuranceToPatient(insurance,1L);

        //System.out.println(patient);

        Patient updatedPatient = insuranceService.disassociateInsuranceFromPatient(1L);

        System.out.println(updatedPatient);
    }


    @Test
    public void testAppointment(){
        Appointment appointment = Appointment.builder()
                .reason("Fever")
                .appointmentTime(LocalDateTime.of(2025,12,1,12,30))
                .build();

        Appointment newAppointment = appointmentService.createNewAppointment(appointment,2L,1L);

        //System.out.println(newAppointment);

        //Reassign Appointment to a new Doctor
        appointmentService.reAssignAppointmentToAnotherDoctor(1L,3L);
    }
}
