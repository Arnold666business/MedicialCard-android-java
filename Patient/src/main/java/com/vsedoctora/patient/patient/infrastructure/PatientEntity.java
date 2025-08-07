package com.vsedoctora.patient.patient.infrastructure;

import com.vsedoctora.patient.appointment.infrastructure.AppointmentEntity;
import com.vsedoctora.patient.review.infrastructure.ReviewEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
@Table(name = "patients")
public class PatientEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(unique = true)
    private String login;

    private String password;

    private String email;

    private String phone;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "date_of_registration")
    private LocalDate dateOfRegistration = LocalDate.now();

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<AppointmentEntity> appointmentEntities = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<ReviewEntity> reviewEntities = new ArrayList<>();

    public void addAppointment(AppointmentEntity appointmentEntity){
        this.appointmentEntities.add(appointmentEntity);
    }

    public void addReview(ReviewEntity review){
        this.reviewEntities.add(review);
    }

}
