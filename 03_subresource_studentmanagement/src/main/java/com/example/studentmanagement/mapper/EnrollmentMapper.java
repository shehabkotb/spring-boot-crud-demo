package com.example.studentmanagement.mapper;

import com.example.studentmanagement.entity.EnrollmentEntity;
import com.example.studentmanagement.model.Enrollment;
import com.example.studentmanagement.model.EnrollmentCreate;
import com.example.studentmanagement.model.EnrollmentUpdate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EnrollmentMapper {

    @Mapping(target = "student", ignore = true)
    @Mapping(target = "course", ignore = true)
    Enrollment toResponse(EnrollmentEntity entity);

    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "student", ignore = true)
//    @Mapping(target = "course", ignore = true)
    EnrollmentEntity toEntity(EnrollmentCreate input);

    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "student", ignore = true)
//    @Mapping(target = "course", ignore = true)
//    @Mapping(target = "enrolledAt", ignore = true)
    void updateStatus(EnrollmentUpdate input, @MappingTarget EnrollmentEntity entity);
}
