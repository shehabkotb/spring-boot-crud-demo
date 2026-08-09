package com.example.studentmanagement.controller;

import com.example.studentmanagement.api.CoursesApi;
import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.CoursePatch;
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
    public ResponseEntity<Course> createCourse(Course course) {
        Course created = courseService.create(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Override
    public ResponseEntity<Course> replaceCourse(Long id, Course course) {
        return ResponseEntity.ok(courseService.replace(id, course));
    }

    @Override
    public ResponseEntity<Course> updateCourse(Long id, CoursePatch patch) {
        Course course = new Course();
        course.setCode(patch.getCode());
        course.setTitle(patch.getTitle());
        course.setDescription(patch.getDescription());
        course.setCredits(patch.getCredits());
        course.setFee(patch.getFee());
        course.setLevel(patch.getLevel());
        course.setPublished(patch.getPublished());
        return ResponseEntity.ok(courseService.update(id, course));
    }

    @Override
    public ResponseEntity<Void> deleteCourseById(Long id) {
        courseService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
