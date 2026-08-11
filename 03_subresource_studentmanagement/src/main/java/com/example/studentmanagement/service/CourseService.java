package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.CourseCreate;
import com.example.studentmanagement.model.CourseUpdate;
import com.example.studentmanagement.entity.CourseEntity;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.mapper.CourseMapper;
import com.example.studentmanagement.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public CourseService(CourseRepository courseRepository, CourseMapper courseMapper) {
        this.courseRepository = courseRepository;
        this.courseMapper = courseMapper;
    }

    @Transactional(readOnly = true)
    public List<Course> findAll() {
        return courseRepository.findAll().stream().map(courseMapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public Course findById(Long id) {
        return courseMapper.toDto(findEntityById(id));
    }

    @Transactional
    public Course create(CourseCreate dto) {
        return courseMapper.toDto(courseRepository.save(courseMapper.toEntity(dto)));
    }

    @Transactional
    public Course replace(Long id, CourseCreate dto) {
        CourseEntity entity = findEntityById(id);
        courseMapper.replace(dto, entity);
        return courseMapper.toDto(courseRepository.save(entity));
    }

    @Transactional
    public Course update(Long id, CourseUpdate dto) {
        CourseEntity entity = findEntityById(id);
        courseMapper.patch(dto, entity);
        return courseMapper.toDto(courseRepository.save(entity));
    }

    @Transactional
    public void deleteById(Long id) {
        courseRepository.delete(findEntityById(id));
    }

    private CourseEntity findEntityById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", id));
    }
}
