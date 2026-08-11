package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.EnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<EnrollmentEntity, Long> {

    @Query("select e from EnrollmentEntity e join fetch e.student")
    List<EnrollmentEntity> findAllWithStudent();

    @Query("select e from EnrollmentEntity e join fetch e.course")
    List<EnrollmentEntity> findAllWithCourse();

    @Query("select e from EnrollmentEntity e join fetch e.student join fetch e.course")
    List<EnrollmentEntity> findAllWithStudentAndCourse();

    @Query("select e from EnrollmentEntity e join fetch e.student join fetch e.course where e.id = :id")
    Optional<EnrollmentEntity> findByIdWithStudentAndCourse(Long id);
}
