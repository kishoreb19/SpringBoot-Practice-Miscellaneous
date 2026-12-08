package com.example.HospitalManagementApplication.dto;

import com.example.HospitalManagementApplication.entity.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodGroupCountDto {
    private BloodGroupType bloodGroupType;
    private Long count;
}
