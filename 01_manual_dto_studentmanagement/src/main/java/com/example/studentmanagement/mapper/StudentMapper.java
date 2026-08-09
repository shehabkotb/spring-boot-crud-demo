package com.example.studentmanagement.mapper;

import com.example.studentmanagement.dto.StudentDto;
import com.example.studentmanagement.entity.StudentEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StudentMapper {

    StudentDto toDto(StudentEntity entity);

    @Mapping(target = "id", ignore = true)
    StudentEntity toEntity(StudentDto dto);

    @Mapping(target = "id", ignore = true)
    void replace(StudentDto dto, @MappingTarget StudentEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void patch(StudentDto dto, @MappingTarget StudentEntity entity);
}
