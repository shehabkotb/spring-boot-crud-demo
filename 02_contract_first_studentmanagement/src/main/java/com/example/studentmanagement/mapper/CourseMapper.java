package com.example.studentmanagement.mapper;

import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.entity.CourseEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CourseMapper {

    Course toDto(CourseEntity entity);

    @Mapping(target = "id", ignore = true)
    CourseEntity toEntity(Course dto);

    @Mapping(target = "id", ignore = true)
    void replace(Course dto, @MappingTarget CourseEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void patch(Course dto, @MappingTarget CourseEntity entity);
}
