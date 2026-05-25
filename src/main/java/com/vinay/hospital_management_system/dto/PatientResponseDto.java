package com.vinay.hospital_management_system.dto;

import lombok.Data;

@Data
public class PatientResponseDto {

    private Long id;
    private String name;
    private String gender;
    private String createdAt;
    private String birthDate;
    private String bloodGroup;

}
