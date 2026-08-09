package com.example.studentmanagement.controller;

import com.example.studentmanagement.api.EnrollmentsApi;
import com.example.studentmanagement.model.Enrollment;
import com.example.studentmanagement.model.EnrollmentPatch;
import com.example.studentmanagement.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EnrollmentController implements EnrollmentsApi {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @Override
    public ResponseEntity<List<Enrollment>> findAllEnrollments() {
        return ResponseEntity.ok(enrollmentService.findAll());
    }

    @Override
    public ResponseEntity<Enrollment> findEnrollmentById(Long id) {
        return ResponseEntity.ok(enrollmentService.findById(id));
    }

    @Override
    public ResponseEntity<Enrollment> createEnrollment(Enrollment enrollment) {
        Enrollment created = enrollmentService.create(enrollment);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Override
    public ResponseEntity<Enrollment> replaceEnrollment(Long id, Enrollment enrollment) {
        return ResponseEntity.ok(enrollmentService.replace(id, enrollment));
    }

    @Override
    public ResponseEntity<Enrollment> updateEnrollment(Long id, EnrollmentPatch patch) {
        Enrollment enrollment = new Enrollment();
        enrollment.setStudentId(patch.getStudentId());
        enrollment.setCourseId(patch.getCourseId());
        enrollment.setEnrolledAt(patch.getEnrolledAt());
        enrollment.setStatus(patch.getStatus());
        return ResponseEntity.ok(enrollmentService.update(id, enrollment));
    }

    @Override
    public ResponseEntity<Void> deleteEnrollmentById(Long id) {
        enrollmentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
