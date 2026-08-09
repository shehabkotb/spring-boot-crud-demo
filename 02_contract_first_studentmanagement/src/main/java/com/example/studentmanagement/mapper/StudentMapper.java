package com.example.studentmanagement.mapper;

import com.example.studentmanagement.model.Student;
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
    StudentEntity toEntity(Student dto);

    @Mapping(target = "id", ignore = true)
    void replace(Student dto, @MappingTarget StudentEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void patch(Student dto, @MappingTarget StudentEntity entity);
}
