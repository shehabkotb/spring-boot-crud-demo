package com.example.studentmanagement.controller;

import com.example.studentmanagement.api.EnrollmentsApi;
import com.example.studentmanagement.model.Enrollment;
import com.example.studentmanagement.model.EnrollmentCreate;
import com.example.studentmanagement.model.EnrollmentExpansion;
import com.example.studentmanagement.model.EnrollmentUpdate;
import com.example.studentmanagement.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

@RestController
public class EnrollmentController implements EnrollmentsApi {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @Override
    public ResponseEntity<List<Enrollment>> findAllEnrollments(Set<EnrollmentExpansion> expand) {
        return ResponseEntity.ok(enrollmentService.findAll(expand));
    }

    @Override
    public ResponseEntity<Enrollment> findEnrollmentById(Long id) {
        return ResponseEntity.ok(enrollmentService.findById(id));
    }

    @Override
    public ResponseEntity<Enrollment> createEnrollment(EnrollmentCreate input,
                                                        Set<EnrollmentExpansion> expand) {
        Enrollment created = enrollmentService.create(input, expand);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Override
    public ResponseEntity<Enrollment> updateEnrollment(Long id, EnrollmentUpdate input) {
        return ResponseEntity.ok(enrollmentService.updateStatus(id, input));
    }

    @Override
    public ResponseEntity<Void> deleteEnrollmentById(Long id) {
        enrollmentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
