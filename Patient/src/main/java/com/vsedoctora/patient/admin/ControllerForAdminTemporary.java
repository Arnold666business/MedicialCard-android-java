package com.vsedoctora.patient.admin;

import com.vsedoctora.patient.appointment.domain.Status;
import com.vsedoctora.patient.appointment.infrastructure.AppointmentMapper;
import com.vsedoctora.patient.appointment.infrastructure.AppointmentService;
import com.vsedoctora.patient.appointment.infrastructure.dto.AppointmentDto;
import com.vsedoctora.patient.doctor.infrastructure.DoctorMapper;
import com.vsedoctora.patient.doctor.infrastructure.DoctorService;
import com.vsedoctora.patient.doctor.infrastructure.dto.DoctorDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
public class ControllerForAdminTemporary {
    private final DoctorService doctorService;
    private final DoctorMapper doctorMapper;

    private final AppointmentMapper appointmentMapper;
    private final AppointmentService appointmentService;

    @PostMapping("/category")
    @ResponseStatus(HttpStatus.CREATED)
    public Long createCategory(@RequestParam("title") String title){
        return doctorService.createDoctorCategory(title);
    }

    @PostMapping("/doctor/{category_id}")
    @ResponseStatus(HttpStatus.CREATED)
    public void createDoctor(@PathVariable("category_id") Long categoryId, @RequestBody DoctorDto dto){
        doctorService.addDoctorToCategory(doctorMapper.toEntity(dto), categoryId);
    }

    @PostMapping("/appointment")
    @ResponseStatus(HttpStatus.CREATED)
    public void createAppointment(@RequestBody AppointmentDto appointmentDto){
        appointmentService.save(appointmentMapper.toEntity(appointmentDto), appointmentDto.getPatientId(), appointmentDto.getDoctorId());
    }

    @GetMapping("/appointment/{appointment_id}")
    public void setAppointmentsStatus(@PathVariable("appointment_id") Long id, @RequestParam("status") Status status ){
        appointmentService.setStatus(id, status);
    }


}
