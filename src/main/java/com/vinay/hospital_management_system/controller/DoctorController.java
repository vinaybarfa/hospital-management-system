package com.vinay.hospital_management_system.controller;

import com.vinay.hospital_management_system.entity.Appointment;
import com.vinay.hospital_management_system.entity.User;
import com.vinay.hospital_management_system.service.AppointmentService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/doctors")
public class DoctorController {

    private final AppointmentService appointmentService;

    public ResponseEntity<List<Appointment>> getAppointmentOfDoctor() {

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        return ResponseEntity.ok(appointmentService.getAllAppointmentsOfDoctor(user.getId()));
    }



}
