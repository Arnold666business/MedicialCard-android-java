package com.vsedoctora.patient.doctor.infrastructure;

import com.vsedoctora.patient.appointment.infrastructure.AppointmentEntity;
import com.vsedoctora.patient.review.infrastructure.ReviewEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "doctors")
@Setter
@Getter
public class DoctorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE) 
    private Long id;

    private String phone;


    @Column(name = "url_to_photo")
    private String photoUrl;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "first_name")
    private String firstName;

    private Double rating = 0.0;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private CategoryEntity category;

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<AppointmentEntity> appointmentEntities = new ArrayList<>();

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<ReviewEntity> reviewEntities = new ArrayList<>();

    public void addAppointment(AppointmentEntity appointmentEntity){
        this.appointmentEntities.add(appointmentEntity);
    }

    public void addReview(ReviewEntity review){
        this.reviewEntities.add(review);
    }
}
