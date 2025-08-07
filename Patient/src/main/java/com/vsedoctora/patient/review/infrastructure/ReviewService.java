package com.vsedoctora.patient.review.infrastructure;

import com.vsedoctora.patient.doctor.infrastructure.DoctorEntity;
import com.vsedoctora.patient.doctor.infrastructure.DoctorService;
import com.vsedoctora.patient.patient.infrastructure.PatientEntity;
import com.vsedoctora.patient.patient.infrastructure.PatientSerivce;
import com.vsedoctora.patient.review.domain.Grade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final PatientSerivce patientSerivce;
    private final DoctorService doctorService;

    @Transactional(readOnly = true)
    public List<ReviewEntity> findDoctorReviewsByPatient(PatientEntity patient, DoctorEntity doctor){
        return reviewRepository.findReviewEntitiesByPatientAndDoctor(patient, doctor);
    }

    @Transactional
    public void save(Long patientId, Long doctorId, String text, Integer grade){
        System.out.println(grade);
        System.out.println(doctorId);
        System.out.println(patientId);
        ReviewEntity review = new ReviewEntity(text, Grade.fromValue(grade));

        PatientEntity patient = patientSerivce.findByIdOrElseTrow(patientId);
        DoctorEntity doctor = doctorService.findDoctorByIdOrThrowException(doctorId);

        review.setPatient(patient);
        review.setDoctor(doctor);

        patient.addReview(review);
        doctor.addReview(review);

        reviewRepository.save(review);
    }

    @Transactional(readOnly = true)
    public List<ReviewEntity> getAll(Long doctorId){
        return reviewRepository.findReviewEntitiesByDoctor(doctorService.findDoctorByIdOrThrowException(doctorId));
    }


}
