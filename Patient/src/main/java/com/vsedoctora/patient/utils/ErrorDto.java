package com.vsedoctora.patient.utils;

import lombok.NoArgsConstructor;


public class ErrorDto {

    public ErrorDto(String message){
        this.message = message;
    }
    private final String message;

    public String getMessage(){
        return message;
    }

}
