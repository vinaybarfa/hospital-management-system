package com.vinay.hospital_management_system.controller;

import com.vinay.hospital_management_system.entity.Patient;
import com.vinay.hospital_management_system.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/public")
public class PatientController {

    private final PatientService patientService;

    @Cacheable
    @GetMapping("/get/{id}")
    public Patient getById(@PathVariable Long id){
        return this.patientService.getPatientById(id);
    }

    @Cacheable
    @GetMapping("/patients")
    public List<Patient> getPatients(){
        return this.patientService.getAllPatient();
    }

    @CachePut
    @PostMapping("/post")
    public Patient addPatients(@RequestBody Patient patient){
        return this.patientService.addPatient(patient);
    }

    @CachePut
    @PutMapping("/update-patient/{id}")
    public Patient updatePatient(@RequestBody Patient patient,@PathVariable Long id) {
        return patientService.updatePatientById(id,patient);
    }

    @CachePut
    @PatchMapping("/partial-update-patient/{id}")
    public Patient patialUpdatePatient(@PathVariable Long id, Map<String, Object> map) {
        return patientService.updatePatientPartiallyById(id, map);
    }

    @CacheEvict
    @DeleteMapping("/removeProduct/{id}")
    public ResponseEntity<Void> removeProduct(@PathVariable Long id) {
        patientService.removeProduct(id);
        return ResponseEntity.noContent().build(); // HTTP 204
    }

}
