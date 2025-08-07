package com.vsedoctora.patient.review.infrastructure;

import com.vsedoctora.patient.doctor.infrastructure.DoctorEntity;
import com.vsedoctora.patient.patient.infrastructure.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<ReviewEntity, Long> {
    List<ReviewEntity> findReviewEntitiesByPatientAndDoctor(PatientEntity patient, DoctorEntity doctor);

    List<ReviewEntity> findReviewEntitiesByDoctor(DoctorEntity doctor);
}
