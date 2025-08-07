package com.vsedoctora.patient.patient.exception;

import com.vsedoctora.patient.utils.ErrorDto;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ControllerAdvice {
    @ExceptionHandler(FieldAlreadyExists.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public String  fieldAlreadyExist(FieldAlreadyExists exception){
        return exception.getMessage();
    }
}

