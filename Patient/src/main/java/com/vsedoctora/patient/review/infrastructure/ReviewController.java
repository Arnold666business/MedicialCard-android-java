package com.vsedoctora.patient.review.infrastructure;

import com.vsedoctora.patient.review.infrastructure.dto.ReviewToInputDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ReviewController {
    private final ReviewService reviewService;


    @PostMapping("/reviews")
    public void sendReview(@RequestBody ReviewToInputDto reviewRequest){
        System.out.println(reviewRequest.doctorId());
        System.out.println(reviewRequest.grade());
        System.out.println(reviewRequest.grade().toString());
        reviewService.save(reviewRequest.patientId(), reviewRequest.doctorId(), reviewRequest.text(), Integer.parseInt(reviewRequest.grade()));
    }

    @GetMapping("/reviews/{doctor_id}")
    public List<ReviewToInputDto> getReviews(@PathVariable("doctor_id") Long doctorId){
        return reviewService.getAll(doctorId).stream()
                .map(entity -> {
                    System.out.println(entity.getGrade().toString()); return new ReviewToInputDto(entity.getText(),
                        entity.getGrade().getValue().toString(),
                        entity.getPatient().getId(),
                        entity.getDoctor().getId());}).collect(Collectors.toList());
    }

}
