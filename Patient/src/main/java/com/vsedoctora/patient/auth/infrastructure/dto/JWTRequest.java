package com.vsedoctora.patient.auth.infrastructure.dto;

import lombok.Data;

@Data
public class JWTRequest {
    public JWTRequest(String jwt, Long patientId){
        this.jwt = jwt;
        this.patientId = patientId;
    }
    private String jwt;
    private Long patientId;
}
