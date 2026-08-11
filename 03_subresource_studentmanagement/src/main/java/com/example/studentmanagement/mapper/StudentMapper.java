package com.example.studentmanagement.mapper;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.model.StudentCreate;
import com.example.studentmanagement.model.StudentRefOrValue;
import com.example.studentmanagement.model.StudentUpdate;
import com.example.studentmanagement.entity.StudentEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StudentMapper {

    Student toDto(StudentEntity entity);

    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "enrollments", ignore = true)
    StudentEntity toEntity(StudentCreate dto);

    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "enrollments", ignore = true)
    void replace(StudentCreate dto, @MappingTarget StudentEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "enrollments", ignore = true)
    void patch(StudentUpdate dto, @MappingTarget StudentEntity entity);

    @Mapping(target = "href", ignore = true)
    StudentRefOrValue toRefOrValue(StudentEntity entity);
}
