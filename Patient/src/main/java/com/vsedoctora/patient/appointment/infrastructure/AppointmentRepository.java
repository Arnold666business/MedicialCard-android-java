package com.vsedoctora.patient.appointment.infrastructure;

import com.vsedoctora.patient.appointment.domain.Status;
import com.vsedoctora.patient.doctor.infrastructure.DoctorEntity;
import com.vsedoctora.patient.patient.infrastructure.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {
    List<AppointmentEntity> findAppointmentEntitiesByPatientAndDoctorAndStatus(PatientEntity patient, DoctorEntity doctor, Status status);
    List<AppointmentEntity> findAppointmentEntitiesByPatientOrderByDateDesc(PatientEntity patient);
}
