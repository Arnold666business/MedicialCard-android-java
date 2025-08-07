package com.vsedoctora.patient.appointment.infrastructure.dto;

import com.vsedoctora.patient.appointment.domain.Status;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@Data
public class AppointmentDto {
    private Long patientId;
    private Long doctorId;
    private String reason;
    private String date;
    private Status status;
}
