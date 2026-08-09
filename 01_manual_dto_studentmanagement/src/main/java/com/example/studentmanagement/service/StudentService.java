package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.StudentDto;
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
    public List<StudentDto> findAll() {
        return studentRepository.findAll().stream().map(studentMapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public StudentDto findById(Long id) {
        return studentMapper.toDto(findEntityById(id));
    }

    @Transactional
    public StudentDto create(StudentDto dto) {
        return studentMapper.toDto(studentRepository.save(studentMapper.toEntity(dto)));
    }

    @Transactional
    public StudentDto replace(Long id, StudentDto dto) {
        StudentEntity entity = findEntityById(id);
        studentMapper.replace(dto, entity);
        return studentMapper.toDto(studentRepository.save(entity));
    }

    @Transactional
    public StudentDto update(Long id, StudentDto dto) {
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
