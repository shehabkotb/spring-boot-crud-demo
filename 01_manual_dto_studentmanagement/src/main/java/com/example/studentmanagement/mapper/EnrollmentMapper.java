package com.example.studentmanagement.mapper;

import com.example.studentmanagement.dto.EnrollmentDto;
import com.example.studentmanagement.entity.EnrollmentEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EnrollmentMapper {

    EnrollmentDto toDto(EnrollmentEntity entity);

    @Mapping(target = "id", ignore = true)
    EnrollmentEntity toEntity(EnrollmentDto dto);

    @Mapping(target = "id", ignore = true)
    void replace(EnrollmentDto dto, @MappingTarget EnrollmentEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void patch(EnrollmentDto dto, @MappingTarget EnrollmentEntity entity);
}
