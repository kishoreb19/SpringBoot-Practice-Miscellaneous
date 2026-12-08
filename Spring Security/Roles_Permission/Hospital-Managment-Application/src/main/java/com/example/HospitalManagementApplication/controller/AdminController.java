package com.example.HospitalManagementApplication.controller;

import com.example.HospitalManagementApplication.dto.PatientResponseDto;
import com.example.HospitalManagementApplication.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PatientService patientService;

    @GetMapping("/patients")
    public ResponseEntity<List<PatientResponseDto>> getAllPatients(
            @RequestParam(value = "page", defaultValue = "0") Integer pageNo,
            @RequestParam(value = "size", defaultValue = "10") Integer pageSize)
    {
        return ResponseEntity.status(HttpStatus.OK).body(patientService.getAllPatients(pageNo,pageSize));
    }
}
