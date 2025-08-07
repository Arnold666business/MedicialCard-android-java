package com.vsedoctora.patient.auth.exception;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;


public class CustomJWTAuthenticationException extends AuthenticationException {

    public CustomJWTAuthenticationException(String message, Throwable cause){
        super(message, cause);
    }

    public CustomJWTAuthenticationException(String message) {
        super(message);
    }



}
