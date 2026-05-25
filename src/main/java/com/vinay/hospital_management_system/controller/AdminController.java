package com.vinay.hospital_management_system.controller;


import com.vinay.hospital_management_system.dto.DoctorResponseDto;
import com.vinay.hospital_management_system.dto.OnBoardDoctorRequestDto;
import com.vinay.hospital_management_system.dto.PatientResponseDto;
import com.vinay.hospital_management_system.entity.User;
import com.vinay.hospital_management_system.service.DoctorService;
import com.vinay.hospital_management_system.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PatientService patientService;
    private final DoctorService doctorService;

    @GetMapping("/patients")
    public ResponseEntity<List<PatientResponseDto>> getAllPatient(@RequestParam(value = "page",defaultValue = "0") Integer pageNumber,
                                                                  @RequestParam(value = "size", defaultValue = "10") Integer pageSize){

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); // From here we get user

        return ResponseEntity.status(HttpStatus.OK).body(patientService.getAllPage(pageNumber, pageSize)); // we can do this
//        return ResponseEntity.ok(patientService.getAllPage(pageNumber, pageSize));
    }

    @PostMapping("/onBoardNewDoctor")
    public ResponseEntity<DoctorResponseDto> onBoardNewDoctor(@RequestBody OnBoardDoctorRequestDto onBoardDoctorRequestDto) {
       return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.onBoardNewDoctor(onBoardDoctorRequestDto));
    }


}
