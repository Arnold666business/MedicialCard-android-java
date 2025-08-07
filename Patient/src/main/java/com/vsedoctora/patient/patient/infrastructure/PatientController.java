package com.vsedoctora.patient.patient.infrastructure;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PatientController {
    private final PatientMapper patientMapper;
    private final PatientSerivce patientSerivce;


    @GetMapping("/patient/{patient_id}")
    @ResponseStatus(HttpStatus.OK)
    public PatientDto getPatient(@PathVariable("patient_id") Long id){
        return patientMapper.toDto(patientSerivce.findByIdOrElseTrow(id));

    }

}
