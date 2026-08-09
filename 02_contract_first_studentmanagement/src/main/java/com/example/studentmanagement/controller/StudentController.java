package com.example.studentmanagement.controller;

import com.example.studentmanagement.api.StudentsApi;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.model.StudentPatch;
import com.example.studentmanagement.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController implements StudentsApi {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Override
    public ResponseEntity<List<Student>> findAllStudents() {
        return ResponseEntity.ok(studentService.findAll());
    }

    @Override
    public ResponseEntity<Student> findStudentById(Long id) {
        return ResponseEntity.ok(studentService.findById(id));
    }

    @Override
    public ResponseEntity<Student> createStudent(Student student) {
        Student created = studentService.create(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Override
    public ResponseEntity<Student> replaceStudent(Long id, Student student) {
        return ResponseEntity.ok(studentService.replace(id, student));
    }

    @Override
    public ResponseEntity<Student> updateStudent(Long id, StudentPatch patch) {
        Student student = new Student();
        student.setFirstName(patch.getFirstName());
        student.setLastName(patch.getLastName());
        student.setEmail(patch.getEmail());
        student.setDateOfBirth(patch.getDateOfBirth());
        student.setActive(patch.getActive());
        return ResponseEntity.ok(studentService.update(id, student));
    }

    @Override
    public ResponseEntity<Void> deleteStudentById(Long id) {
        studentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
