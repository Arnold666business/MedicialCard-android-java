package com.vsedoctora.patient.auth.infrastructure.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class RegisterPatientRequest {

    private String login;

    private String password;

    private String phone;

    private String email;

    private String lastName;

    private String firstName;

    private String birthDate;
}
