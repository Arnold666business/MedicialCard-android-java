package com.vsedoctora.patient.doctor.infrastructure;

import com.vsedoctora.patient.doctor.infrastructure.dto.DoctorDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DoctorMapper {
    @Mapping(target = "rating", ignore = true)//lutii kostiiil
    DoctorEntity toEntity(DoctorDto dto);

    @Mapping(target = "doctorId", source = "id")
    DoctorDto toDto(DoctorEntity entity);
}
