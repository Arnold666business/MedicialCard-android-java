package com.vsedoctora.patient.doctor.infrastructure;

import com.vsedoctora.patient.doctor.infrastructure.dto.CategoryDto;
import com.vsedoctora.patient.doctor.infrastructure.dto.DoctorDto;
import com.vsedoctora.patient.doctor.infrastructure.dto.DoctorProfile;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.print.Doc;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class DoctorController {
    private final DoctorService doctorService;
    private final DoctorMapper doctorMapper;

    @GetMapping("/category")
    @ResponseStatus(HttpStatus.OK)
    public List<CategoryDto> getAllCategories(){
        return doctorService.getAllCategories().stream().map(entity -> new CategoryDto(entity.getTitle(), entity.getId())).toList();
    }


    @GetMapping("/doctors/{category_id}")
    public List<DoctorDto> getDoctors(@PathVariable("category_id") Long categoryId){
        return doctorService.findAllByCategoryId(categoryId).stream().map(e -> {
            System.out.println(e.getRating());
            DoctorDto doctor = doctorMapper.toDto(e);
            System.out.println(doctor.getDoctorId());
            System.out.println(doctor.getRating());
            System.out.println(doctor.getFirstName());
            return doctor;
        }).toList();
    }

    @GetMapping("/doctors/{category_id}/sort-by-rating")
    public List<DoctorDto> getDoctorsSort(@PathVariable("category_id") Long categoryId){
        return doctorService.findAllByCategoryId(categoryId, true).stream().map(doctorMapper::toDto).toList();
    }


    @GetMapping("/doctor/{doctor_id}")
    public DoctorProfile getDoctor(@PathVariable("doctor_id") Long doctorId){
        DoctorEntity doc = doctorService.findDoctorByIdOrThrowException(doctorId);
        return new DoctorProfile(doctorMapper.toDto(doc), doc.getCategory().getTitle());//odnoi lambdoi!!
    }

    @GetMapping("/doctor/{doctor_id}/rating/recalculation")
    public void recalculateDoctorRating(@PathVariable("doctor_id") Long id){
        doctorService.recalculateRating(id);
    }



}
