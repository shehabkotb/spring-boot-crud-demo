package com.example.studentmanagement.mapper;

import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.CourseCreate;
import com.example.studentmanagement.model.CourseRefOrValue;
import com.example.studentmanagement.model.CourseUpdate;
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
//    @Mapping(target = "enrollments", ignore = true)
    CourseEntity toEntity(CourseCreate dto);

    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "enrollments", ignore = true)
    void replace(CourseCreate dto, @MappingTarget CourseEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "enrollments", ignore = true)
    void patch(CourseUpdate dto, @MappingTarget CourseEntity entity);

    @Mapping(target = "href", ignore = true)
    CourseRefOrValue toRefOrValue(CourseEntity entity);
}
