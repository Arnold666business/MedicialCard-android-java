package com.vsedoctora.patient.appointment.infrastructure;

import com.vsedoctora.patient.appointment.domain.Status;
import com.vsedoctora.patient.doctor.infrastructure.DoctorEntity;
import com.vsedoctora.patient.patient.infrastructure.PatientEntity;
import jakarta.persistence.*;
import lombok.*;


import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Entity
@Table(name = "appointments")
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    private String reason;

    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private PatientEntity patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private DoctorEntity doctor;


}
