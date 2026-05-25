package com.vinay.hospital_management_system.service;

import com.vinay.hospital_management_system.entity.Appointment;
import com.vinay.hospital_management_system.entity.Doctor;
import com.vinay.hospital_management_system.entity.Patient;
import com.vinay.hospital_management_system.repository.AppointmentRepository;
import com.vinay.hospital_management_system.repository.DoctorRepository;
import com.vinay.hospital_management_system.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    @Secured("ROLE_PATIENT")
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new EntityNotFoundException("Doctor entity not found"));
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        if (appointment.getId() != null) {
            throw new IllegalArgumentException("Appointment should not have");
        }

            appointment.setPatient(patient);
            appointment.setDoctor(doctor);

            patient.getAppointments().add(appointment);
//            doctor.getAppointment().add(appointment);

            return appointmentRepository.save(appointment);
    }

    @Transactional
    @PreAuthorize("hasAuthority('appointment:write') OR (hasRole('DOCTOR') or #doctorId == authentication.principle.id)")
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();

        appointment.setDoctor(doctor);
        doctor.getAppointment().add(appointment); // this just for bi-direction mapping

        return appointment;

    }
    // below we define expression in SPGL formate, Here we are secure at method level
    @PreAuthorize("hasRole('ADMIN') AND (hasRole('DOCTOR') or #doctorId == authentication.principle.id)")
    public List<Appointment> getAllAppointmentsOfDoctor(Long id) {
        List<Appointment> all = appointmentRepository.findAll();
        return all;
    }
}


