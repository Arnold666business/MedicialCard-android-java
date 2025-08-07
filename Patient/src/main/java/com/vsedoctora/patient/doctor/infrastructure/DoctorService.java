package com.vsedoctora.patient.doctor.infrastructure;

import com.vsedoctora.patient.review.infrastructure.ReviewEntity;
import com.vsedoctora.patient.review.infrastructure.ReviewRepository;
import com.vsedoctora.patient.utils.DoctorRatingManagement;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final CategoryRepository categoryRepository;
    private final DoctorRepository doctorRepository;


    @Transactional(readOnly = true)
    public List<CategoryEntity> getAllCategories(){
        return categoryRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<DoctorEntity> findAllByCategoryId(Long categoryId){
        return this.findAllByCategoryId(categoryId, null);
    }

    @Transactional(readOnly = true)
    public List<DoctorEntity> findAllByCategoryId(Long categoryId, Boolean sortedByRating){
        CategoryEntity categoryEntity = findCategoryOrThrowException(categoryId);
        if(sortedByRating != null) {
            return doctorRepository.findAllByCategoryOrderByRatingDesc(categoryEntity);
        }

        return categoryEntity.getDoctorEntities();
    }

    @Transactional
    public Long createDoctorCategory(String title){
        CategoryEntity categoryEntity = new CategoryEntity(title);
        categoryRepository.save(categoryEntity);
        return categoryEntity.getId();
    }


    @Transactional
    public void addDoctorToCategory(DoctorEntity doctor, Long categoryId){
        CategoryEntity categoryEntity = findCategoryOrThrowException(categoryId);
        categoryEntity.setDoctor(doctor);
        doctor.setCategory(categoryEntity);
        doctorRepository.save(doctor);
    }

    @Transactional(readOnly = true)
    public CategoryEntity findCategoryOrThrowException(Long id){
        return categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("ненайденоооо катеоригирири"));
    }

    @Transactional(readOnly = true)
    public DoctorEntity findDoctorByIdOrThrowException(Long id){
        return doctorRepository.findById(id).orElseThrow(() -> new RuntimeException("ненайденоооо доктори"));
    }

    @Transactional
    public void recalculateRating(Long doctorId){
        DoctorEntity doctor = findDoctorByIdOrThrowException(doctorId);
        List<DoctorEntity> allDoctors = this.getAllDoctors();
        List<Integer> reviewsGrades = doctor.getReviewEntities().stream().map(rev -> rev.getGrade().getValue()).toList();
        double basePriorityRating = Math.round(allDoctors.stream().mapToDouble(DoctorEntity::getRating).sum()/Double.longBitsToDouble(allDoctors.size()))/100000000000000.0;
        doctor.setRating(DoctorRatingManagement.calculateBayesianRating(reviewsGrades, basePriorityRating));
    }

    public List<DoctorEntity> getAllDoctors(){
        return doctorRepository.findAll();
    }

}
