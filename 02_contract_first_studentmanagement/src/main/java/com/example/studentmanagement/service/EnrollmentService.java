package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Enrollment;
import com.example.studentmanagement.entity.EnrollmentEntity;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.mapper.EnrollmentMapper;
import com.example.studentmanagement.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final EnrollmentMapper enrollmentMapper;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, EnrollmentMapper enrollmentMapper) {
        this.enrollmentRepository = enrollmentRepository;
        this.enrollmentMapper = enrollmentMapper;
    }

    @Transactional(readOnly = true)
    public List<Enrollment> findAll() {
        return enrollmentRepository.findAll().stream().map(enrollmentMapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public Enrollment findById(Long id) {
        return enrollmentMapper.toDto(findEntityById(id));
    }

    @Transactional
    public Enrollment create(Enrollment dto) {
        return enrollmentMapper.toDto(enrollmentRepository.save(enrollmentMapper.toEntity(dto)));
    }

    @Transactional
    public Enrollment replace(Long id, Enrollment dto) {
        EnrollmentEntity entity = findEntityById(id);
        enrollmentMapper.replace(dto, entity);
        return enrollmentMapper.toDto(enrollmentRepository.save(entity));
    }

    @Transactional
    public Enrollment update(Long id, Enrollment dto) {
        EnrollmentEntity entity = findEntityById(id);
        enrollmentMapper.patch(dto, entity);
        return enrollmentMapper.toDto(enrollmentRepository.save(entity));
    }

    @Transactional
    public void deleteById(Long id) {
        enrollmentRepository.delete(findEntityById(id));
    }

    private EnrollmentEntity findEntityById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment", id));
    }
}
