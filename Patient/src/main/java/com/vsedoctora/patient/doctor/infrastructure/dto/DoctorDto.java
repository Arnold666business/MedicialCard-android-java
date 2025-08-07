package com.vsedoctora.patient.doctor.infrastructure.dto;

import com.vsedoctora.patient.doctor.infrastructure.CategoryEntity;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DoctorDto {

    private Long doctorId;

    private String phone;

    private String lastName;

    private String photoUrl;

    private String firstName;

    private Double rating;

}
