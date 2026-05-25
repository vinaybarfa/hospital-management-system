package com.vinay.hospital_management_system.service;


import com.vinay.hospital_management_system.entity.Insurance;
import com.vinay.hospital_management_system.entity.Patient;
import com.vinay.hospital_management_system.repository.InsuranceRepository;
import com.vinay.hospital_management_system.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final PatientRepository patientRepository;
    private final InsuranceRepository insuranceRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient not found with id : "+patientId));
        System.out.println(patient);

        patient.setInsurance(insurance);

        insurance.setPatient(patient);  // Here we set 'Patient' because we want maintaining the bidirectional consistency

        return patient;
    }

    public Patient disacciateInsuranceFromPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("The entity is not present"));

        patient.setInsurance(null);
        return patient;

    }


}
