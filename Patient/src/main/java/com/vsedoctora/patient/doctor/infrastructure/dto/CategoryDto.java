package com.vsedoctora.patient.doctor.infrastructure.dto;

import lombok.Data;

@Data
public class CategoryDto {
    public CategoryDto(String title, Long categoryId){
        this.title = title;
        this.categoryId = categoryId;
    }
    private String title;
    private Long categoryId;

}
