package com.vsedoctora.patient.auth.usecase;

import com.vsedoctora.patient.auth.infrastructure.PatientUserDetails;
import com.vsedoctora.patient.patient.infrastructure.PatientEntity;
import com.vsedoctora.patient.patient.infrastructure.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final PatientRepository patientRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<PatientEntity> patient = patientRepository.findByLogin(username);
        return patient.map(patientEntity -> new PatientUserDetails(
                        patientEntity.getLogin(),
                        patientEntity.getPassword(),
                        patientEntity.getId()))
                .orElseThrow(() -> new UsernameNotFoundException("Not found user with login " + username));
    }

}
