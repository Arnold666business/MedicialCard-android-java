package com.vsedoctora.patient.patient.infrastructure;

import java.time.LocalDate;

public record PatientDto(
        Long id,

        String login,

        String password,

        String email,

        String phone,

        String lastName,

        String firstName,

        String dateOfRegistration,

        String birthDate
) {
}
