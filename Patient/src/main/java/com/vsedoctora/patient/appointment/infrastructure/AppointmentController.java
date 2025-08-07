package com.vsedoctora.patient.appointment.infrastructure;

import com.vsedoctora.patient.appointment.infrastructure.dto.AppointmentDto;
import com.vsedoctora.patient.appointment.infrastructure.dto.ReviewCanRequest;
import com.vsedoctora.patient.doctor.infrastructure.DoctorEntity;
import com.vsedoctora.patient.doctor.infrastructure.DoctorRepository;
import com.vsedoctora.patient.doctor.infrastructure.DoctorService;
import com.vsedoctora.patient.patient.infrastructure.PatientEntity;
import com.vsedoctora.patient.patient.infrastructure.PatientRepository;
import com.vsedoctora.patient.patient.infrastructure.PatientSerivce;
import com.vsedoctora.patient.utils.MailService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;
    private final AppointmentMapper appointmentMapper;
    private final PatientSerivce patientSerivce;
    private final DoctorService doctorService;
    private final MailService mailService;

    @Value("${spring.time-zone}")
    private String zonedId;

    @GetMapping("/appointments")
    public List<AppointmentDto> getAll(){
        return appointmentService.all().stream().map(appointmentMapper::toDto).toList();
    }



    @PostMapping("/appointment")
    public Boolean checkToCanReview(@RequestBody ReviewCanRequest request){
        return appointmentService.canSendReview(patientSerivce.findByIdOrElseTrow(request.patientId()),
                doctorService.findDoctorByIdOrThrowException(request.doctorId()));
    }

    @GetMapping("/{patient_id}/appointment/{doctor_id}")
    public void sendNotificationToCreateAppointment(@PathVariable("patient_id") Long patientId, @PathVariable("doctor_id") Long doctorId){
        PatientEntity patient = patientSerivce.findByIdOrElseTrow(patientId);
        DoctorEntity doctor = doctorService.findDoctorByIdOrThrowException(doctorId);
        String subject = String.format(
                "Пациэнте %s хочет записаться на прием к доктору %s. Его номер %s",
                patient.getFirstName() + patient.getLastName() + patientId,
                doctor.getFirstName() + doctor.getLastName() + doctorId,
                patientSerivce.findByIdOrElseTrow(patientId).getPhone()
                );
        mailService.sendMessage(subject);
    }

    @GetMapping("/appointment/{patient_id}")
    public List<AppointmentDto> getAllAppointment(@PathVariable("patient_id") Long patientId){
        return appointmentService.allOfPatient(patientId).stream().map(appointmentMapper::toDto).toList();
    }

}
