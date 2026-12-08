package com.example.HospitalManagementApplication.controller;

import com.example.HospitalManagementApplication.dto.AppointmentResponseDto;
import com.example.HospitalManagementApplication.dto.DoctorResponseDto;
import com.example.HospitalManagementApplication.dto.OnboardDoctorRequestDto;
import com.example.HospitalManagementApplication.entity.User;
import com.example.HospitalManagementApplication.repository.AppointmentRepository;
import com.example.HospitalManagementApplication.service.AppointmentService;
import com.example.HospitalManagementApplication.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final AppointmentService appointmentService;
    private final DoctorService doctorService;

    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentResponseDto>> getAllAppointmentsOfDoctor(){

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.status(HttpStatus.OK).body(
                appointmentService.getAllAppointmentsOfDoctor(user.getId())
        );
    }

    @PostMapping("/onBoardNewDoctor")
    public ResponseEntity<DoctorResponseDto> onBoardNewDoctor(@RequestBody OnboardDoctorRequestDto onboardDoctorRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                doctorService.onBoardNewDoctor(onboardDoctorRequestDto)
        );
    }
}
