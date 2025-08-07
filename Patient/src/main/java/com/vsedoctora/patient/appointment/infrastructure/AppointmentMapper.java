package com.vsedoctora.patient.appointment.infrastructure;

import com.vsedoctora.patient.appointment.infrastructure.dto.AppointmentDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {//!!!!!!!!!!

    DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH);


    @Mapping(target = "date", expression = "java(toLocalDateTime(appointmentDto.getDate()))")
    AppointmentEntity toEntity(AppointmentDto appointmentDto);

    @Mapping(target = "date", expression = "java(toStringDate(appointmentEntity.getDate()))")
    @Mapping(target = "doctorId", expression = "java(appointmentEntity.getDoctor().getId())")
    @Mapping(target = "patientId", expression = "java(appointmentEntity.getPatient().getId())")
    AppointmentDto toDto(AppointmentEntity appointmentEntity);

    default LocalDateTime toLocalDateTime(String date) {
        return LocalDateTime.parse(date, FORMATTER);
    }

    default String toStringDate(LocalDateTime date) {
        return date.format(FORMATTER);
    }

}
