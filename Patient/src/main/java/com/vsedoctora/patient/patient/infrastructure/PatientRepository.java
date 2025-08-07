package com.vsedoctora.patient.patient.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity, Long> {
    Optional<PatientEntity> findByLogin(String login);
    Optional<PatientEntity> findByPhone(String phone);

    Optional<PatientEntity> findByEmail(String email);
}
