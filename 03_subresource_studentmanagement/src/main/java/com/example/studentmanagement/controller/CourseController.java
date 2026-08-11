package com.example.studentmanagement.controller;

import com.example.studentmanagement.api.CoursesApi;
import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.CourseCreate;
import com.example.studentmanagement.model.CourseUpdate;
import com.example.studentmanagement.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseController implements CoursesApi {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @Override
    public ResponseEntity<List<Course>> findAllCourses() {
        return ResponseEntity.ok(courseService.findAll());
    }

    @Override
    public ResponseEntity<Course> findCourseById(Long id) {
        return ResponseEntity.ok(courseService.findById(id));
    }

    @Override
    public ResponseEntity<Course> createCourse(CourseCreate course) {
        Course created = courseService.create(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Override
    public ResponseEntity<Course> replaceCourse(Long id, CourseCreate course) {
        return ResponseEntity.ok(courseService.replace(id, course));
    }

    @Override
    public ResponseEntity<Course> updateCourse(Long id, CourseUpdate update) {
        return ResponseEntity.ok(courseService.update(id, update));
    }

    @Override
    public ResponseEntity<Void> deleteCourseById(Long id) {
        courseService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
