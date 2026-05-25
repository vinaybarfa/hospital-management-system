package com.vinay.hospital_management_system.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private LocalDateTime appointmentTime;
    @Column(length = 500)
    private String reason;

    @ManyToOne // It is read as , 'Many Appointment To One Patient'
    @ToString.Exclude
    @JoinColumn(name = "patient_id",nullable = false) // This is owing side because, Without Patient Appointment is not exists but Without Appointment Patient will exist
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @ToString.Exclude
    @JoinColumn(nullable = false, name = "doctor_id")
    private Doctor doctor;
}
