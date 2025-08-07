package com.vsedoctora.patient.patient.infrastructure;

import com.vsedoctora.patient.auth.infrastructure.dto.RegisterPatientRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dateOfRegistration", ignore = true)
    @Mapping(target = "birthDate", expression = "java(toLocalDateTime(request.getBirthDate()))")
    PatientEntity fromRegisterPatientRequestToEntity(RegisterPatientRequest request);

    @Mapping(target = "birthDate", expression = "java(toStringDate(patient.getBirthDate()))")
    PatientDto toDto(PatientEntity patient);

    default LocalDate toLocalDateTime(String date) {
        return LocalDate.parse(date, FORMATTER);
    }
    default String toStringDate(LocalDate date) {
        return date.format(FORMATTER);
    }

}

