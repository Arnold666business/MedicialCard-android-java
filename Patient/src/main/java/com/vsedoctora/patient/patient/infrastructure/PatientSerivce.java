package com.vsedoctora.patient.patient.infrastructure;

import com.vsedoctora.patient.patient.exception.FieldAlreadyExists;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PatientSerivce {
    private final PasswordEncoder passwordEncoder;
    private final PatientRepository patientRepository;

    @Transactional
    public Long save(PatientEntity patient){
        checkConflicts(patient);//?
        patient.setPassword(passwordEncoder.encode(patient.getPassword()));
        patientRepository.save(patient);

        return patient.getId();
    }

    public void checkConflicts(PatientEntity patient){
        if(patientRepository.findByLogin(patient.getLogin()).isPresent()){
            System.out.println("дээээээээээээээээээ!");
            throw new FieldAlreadyExists("Login " + patient.getLogin() + "already taken.");
        }
        if(patientRepository.findByPhone(patient.getPhone()).isPresent()){
            throw new FieldAlreadyExists("Phone " + patient.getLogin() + "already taken.");
        }
        if(patientRepository.findByEmail(patient.getEmail()).isPresent()){
            throw new FieldAlreadyExists("Email " + patient.getLogin() + "already taken.");
        }
    }

    @Transactional(readOnly = true)
    public PatientEntity findByIdOrElseTrow(Long id){
        return patientRepository.findById(id).orElseThrow(() -> new RuntimeException("пользователь не найден с айди"+ id) );
    }


}
