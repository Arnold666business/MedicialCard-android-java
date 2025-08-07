package com.vsedoctora.patient.review.infrastructure.dto;


public record ReviewToInputDto(
    String text,
    String grade,
    Long patientId,
    Long doctorId

) {
}
