package com.vsedoctora.patient.appointment.infrastructure;

import com.vsedoctora.patient.appointment.domain.Status;
import com.vsedoctora.patient.appointment.infrastructure.dto.AppointmentDto;
import com.vsedoctora.patient.doctor.infrastructure.DoctorEntity;
import com.vsedoctora.patient.doctor.infrastructure.DoctorRepository;
import com.vsedoctora.patient.doctor.infrastructure.DoctorService;
import com.vsedoctora.patient.patient.infrastructure.PatientEntity;
import com.vsedoctora.patient.patient.infrastructure.PatientRepository;
import com.vsedoctora.patient.patient.infrastructure.PatientSerivce;
import com.vsedoctora.patient.review.infrastructure.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorService doctorService;
    private final PatientSerivce patientSerivce;
    private final ReviewService reviewService;

    @Transactional // !!!!!!!!!!!!!!!!!!!!!!!!!1
    public void save(AppointmentEntity appointmentEntity, Long patientId, Long doctorId){
        PatientEntity patient = patientSerivce.findByIdOrElseTrow(patientId);
        DoctorEntity doctor = doctorService.findDoctorByIdOrThrowException(doctorId);

        appointmentEntity.setStatus(Status.PENDING);

        appointmentEntity.setPatient(patient);
        appointmentEntity.setDoctor(doctor);
        patient.addAppointment(appointmentEntity);
        doctor.addAppointment(appointmentEntity);

        appointmentRepository.save(appointmentEntity);
    }

    @Transactional(readOnly = true)
    public List<AppointmentEntity>  all(){
        return appointmentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Boolean canSendReview(PatientEntity patient, DoctorEntity doctor){
        int countOfAppointmentWithPatient = appointmentRepository.findAppointmentEntitiesByPatientAndDoctorAndStatus(patient, doctor, Status.CONFIRMED).size();
        int countOfReviewWithPatient= reviewService.findDoctorReviewsByPatient(patient, doctor).size();
        return countOfReviewWithPatient < countOfAppointmentWithPatient;
    }

    @Transactional(readOnly = true)
    public List<AppointmentEntity> allOfPatient(Long id){
        return appointmentRepository.findAppointmentEntitiesByPatientOrderByDateDesc(
                patientSerivce.findByIdOrElseTrow(id)
        );
    }

    @Transactional
    public void setStatus(Long id, Status status){
        getAppointmentByIdOrThrow(id).setStatus(status);
    }

    @Transactional
    public AppointmentEntity getAppointmentByIdOrThrow(Long id){
        return appointmentRepository.findById(id).orElseThrow(() -> new RuntimeException("пользователь не найден с айди"+ id) );
    }

}
