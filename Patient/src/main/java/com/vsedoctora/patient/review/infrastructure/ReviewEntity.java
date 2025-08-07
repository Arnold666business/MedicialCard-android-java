package com.vsedoctora.patient.review.infrastructure;

import com.vsedoctora.patient.doctor.infrastructure.DoctorEntity;
import com.vsedoctora.patient.patient.infrastructure.PatientEntity;
import com.vsedoctora.patient.review.domain.Grade;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "reviews")
@Setter
@Getter
@NoArgsConstructor
public class ReviewEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    public ReviewEntity(String text,Grade grade){
        this.text = text;
        this.grade = grade;
    }
    private LocalDateTime date = LocalDateTime.now();

    @Column(length = 5000)
    private String text;

    private Grade grade;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private PatientEntity patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private DoctorEntity doctor;
}
