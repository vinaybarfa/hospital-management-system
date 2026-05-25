package com.vinay.hospital_management_system.service;


import com.vinay.hospital_management_system.dto.DoctorResponseDto;
import com.vinay.hospital_management_system.dto.OnBoardDoctorRequestDto;
import com.vinay.hospital_management_system.entity.Doctor;
import com.vinay.hospital_management_system.entity.Type.RoleType;
import com.vinay.hospital_management_system.entity.User;
import com.vinay.hospital_management_system.repository.DoctorRepository;
import com.vinay.hospital_management_system.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;

    public List<DoctorResponseDto> getAllDoctors(){
        return doctorRepository
                .findAll()
                .stream()
                .map(doctor -> modelMapper
                .map(doctor, DoctorResponseDto.class))
                .collect(Collectors.toList());
    }


    @Transactional // Here it is a transactional context
    public DoctorResponseDto onBoardNewDoctor(OnBoardDoctorRequestDto onBoardDoctorRequestDto) {
        User user = userRepository.findById(onBoardDoctorRequestDto.getUserId()).orElseThrow();

        // Here we check , is Doctor already present in the database
        if (doctorRepository.existsById(onBoardDoctorRequestDto.getUserId())) {
            throw new IllegalArgumentException("Already a doctor");
        }

        // else, We create the Doctor
        Doctor doctor = Doctor.builder()
                .name(onBoardDoctorRequestDto.getName())
                .specialization(onBoardDoctorRequestDto.getSpecialization())
                .user(user)
                .build();

         user.getRoles().add(RoleType.DOCTOR);
            return modelMapper.map(doctorRepository.save(doctor),DoctorResponseDto.class);
        }





    }

