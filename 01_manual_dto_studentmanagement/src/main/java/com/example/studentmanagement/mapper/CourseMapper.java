package com.example.studentmanagement.mapper;

import com.example.studentmanagement.dto.CourseDto;
import com.example.studentmanagement.entity.CourseEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CourseMapper {

    CourseDto toDto(CourseEntity entity);

    @Mapping(target = "id", ignore = true)
    CourseEntity toEntity(CourseDto dto);

    @Mapping(target = "id", ignore = true)
    void replace(CourseDto dto, @MappingTarget CourseEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void patch(CourseDto dto, @MappingTarget CourseEntity entity);
}
