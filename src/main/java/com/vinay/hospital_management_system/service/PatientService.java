package com.vinay.hospital_management_system.service;


import com.vinay.hospital_management_system.dto.PatientResponseDto;
import com.vinay.hospital_management_system.entity.Patient;
import com.vinay.hospital_management_system.repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PatientService {
    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Transactional
    public Patient getPatientById(Long id){
        Patient e1 = patientRepository.findById(id).orElseThrow();

        Patient e2 = patientRepository.findById(id).orElseThrow();

        System.out.println(e1=e2);

        e1.setName("Anshul");
        return e1;
    }

    public List<Patient> getAllPatient() {
        return patientRepository.findAll();
    }

    public Patient addPatient(Patient empolyee){
        Patient save = patientRepository.save(empolyee);
        return save;
    }

    public List<PatientResponseDto> getAllPage(Integer pageNumber, Integer pageSize) {
        return patientRepository.findAllPatient_Using_Paging(PageRequest.of(pageNumber,pageSize))
                .stream()
                .map(patient -> modelMapper.map(patient, PatientResponseDto.class))
                .collect(Collectors.toList());
    }


    public void removeProduct(Long id) {
        patientRepository.deleteById(id);
    }

    public Patient updatePatientById(Long id, Patient newPatient) {
        Patient patient = patientRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Patient not found"));
        modelMapper.map(newPatient, patient);
        return patientRepository.save(newPatient);
    }

    public Patient updatePatientPartiallyById(Long id, Map<String, Object> update) {
        Patient patient = patientRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Patient not found"));

        update.forEach((field, value) ->{
            switch (field) {
                case "name" : patient.setName((String) value);
                break;
                case "email" : patient.setEmail((String) value);
                break;
                default: new IllegalArgumentException("Can't update");
                break;
//                Set<Integer> set = new
            }
        });
        modelMapper.map(update, patient);
        return patientRepository.save(patient);
    }
}
