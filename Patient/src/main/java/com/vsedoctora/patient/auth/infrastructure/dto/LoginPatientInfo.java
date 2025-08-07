package com.vsedoctora.patient.auth.infrastructure.dto;

import lombok.Data;

@Data
public class LoginPatientInfo {
    private String login;

    private String password;
}
