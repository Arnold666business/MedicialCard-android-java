package com.vsedoctora.patient.doctor.infrastructure;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categories")
@Setter
@Getter
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    public CategoryEntity(){}
    public CategoryEntity(String title){
        this.title = title;
    }

    private String title;

    @OneToMany(mappedBy = "category")
    private List<DoctorEntity> doctorEntities = new ArrayList<>();

    public void setDoctor(DoctorEntity doctor){
        doctorEntities.add(doctor);
    }

}
