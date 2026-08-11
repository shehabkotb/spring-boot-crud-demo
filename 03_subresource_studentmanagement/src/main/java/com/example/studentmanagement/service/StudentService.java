package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.model.StudentCreate;
import com.example.studentmanagement.model.StudentUpdate;
import com.example.studentmanagement.entity.StudentEntity;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.mapper.StudentMapper;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    @Transactional(readOnly = true)
    public List<Student> findAll() {
        return studentRepository.findAll().stream().map(studentMapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public Student findById(Long id) {
        return studentMapper.toDto(findEntityById(id));
    }

    @Transactional
    public Student create(StudentCreate dto) {
        return studentMapper.toDto(studentRepository.save(studentMapper.toEntity(dto)));
    }

    @Transactional
    public Student replace(Long id, StudentCreate dto) {
        StudentEntity entity = findEntityById(id);
        studentMapper.replace(dto, entity);
        return studentMapper.toDto(studentRepository.save(entity));
    }

    @Transactional
    public Student update(Long id, StudentUpdate dto) {
        StudentEntity entity = findEntityById(id);
        studentMapper.patch(dto, entity);
        return studentMapper.toDto(studentRepository.save(entity));
    }

    @Transactional
    public void deleteById(Long id) {
        studentRepository.delete(findEntityById(id));
    }

    private StudentEntity findEntityById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));
    }
}
