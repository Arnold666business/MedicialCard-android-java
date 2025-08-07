package com.vsedoctora.patient.auth.infrastructure.dto;

import lombok.Data;

@Data
public class Token {

    public Token(String jwt){
        this.jwt = jwt;
    }
    private final String jwt;
}
