package com.example.studentmanagement.mapper;

import com.example.studentmanagement.model.Enrollment;
import com.example.studentmanagement.entity.EnrollmentEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EnrollmentMapper {

    Enrollment toDto(EnrollmentEntity entity);

    @Mapping(target = "id", ignore = true)
    EnrollmentEntity toEntity(Enrollment dto);

    @Mapping(target = "id", ignore = true)
    void replace(Enrollment dto, @MappingTarget EnrollmentEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void patch(Enrollment dto, @MappingTarget EnrollmentEntity entity);
}
