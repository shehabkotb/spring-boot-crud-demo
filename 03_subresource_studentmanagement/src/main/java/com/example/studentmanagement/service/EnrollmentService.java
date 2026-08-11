package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.CourseEntity;
import com.example.studentmanagement.entity.EnrollmentEntity;
import com.example.studentmanagement.entity.StudentEntity;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.mapper.CourseMapper;
import com.example.studentmanagement.mapper.EnrollmentMapper;
import com.example.studentmanagement.mapper.StudentMapper;
import com.example.studentmanagement.model.CourseRefOrValue;
import com.example.studentmanagement.model.Enrollment;
import com.example.studentmanagement.model.EnrollmentCreate;
import com.example.studentmanagement.model.EnrollmentExpansion;
import com.example.studentmanagement.model.EnrollmentUpdate;
import com.example.studentmanagement.model.StudentRefOrValue;
import com.example.studentmanagement.repository.CourseRepository;
import com.example.studentmanagement.repository.EnrollmentRepository;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URI;
import java.util.List;
import java.util.Set;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentMapper enrollmentMapper;
    private final StudentMapper studentMapper;
    private final CourseMapper courseMapper;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentRepository studentRepository,
                             CourseRepository courseRepository,
                             EnrollmentMapper enrollmentMapper,
                             StudentMapper studentMapper,
                             CourseMapper courseMapper) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentMapper = enrollmentMapper;
        this.studentMapper = studentMapper;
        this.courseMapper = courseMapper;
    }

    @Transactional(readOnly = true)
    public List<Enrollment> findAll(Set<EnrollmentExpansion> expand) {
        boolean student = expands(expand, EnrollmentExpansion.STUDENT);
        boolean course = expands(expand, EnrollmentExpansion.COURSE);
        List<EnrollmentEntity> entities;
        if (student && course) {
            entities = enrollmentRepository.findAllWithStudentAndCourse();
        } else if (student) {
            entities = enrollmentRepository.findAllWithStudent();
        } else if (course) {
            entities = enrollmentRepository.findAllWithCourse();
        } else {
            entities = enrollmentRepository.findAll();
        }
        return entities.stream().map(entity -> toResponse(entity, student, course)).toList();
    }

    @Transactional(readOnly = true)
    public Enrollment findById(Long id) {
        EnrollmentEntity entity = enrollmentRepository.findByIdWithStudentAndCourse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment", id));
        return toResponse(entity, true, true);
    }

    @Transactional
    public Enrollment create(EnrollmentCreate input, Set<EnrollmentExpansion> expand) {
        StudentEntity student = studentRepository.findById(input.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student", input.getStudentId()));
        CourseEntity course = courseRepository.findById(input.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course", input.getCourseId()));

        EnrollmentEntity entity = enrollmentMapper.toEntity(input);
        entity.setStudent(student);
        entity.setCourse(course);

        EnrollmentEntity saved = enrollmentRepository.save(entity);
        return toResponse(saved,
                expands(expand, EnrollmentExpansion.STUDENT),
                expands(expand, EnrollmentExpansion.COURSE));
    }

    @Transactional
    public Enrollment updateStatus(Long id, EnrollmentUpdate input) {
        EnrollmentEntity entity = findEntityById(id);
        enrollmentMapper.updateStatus(input, entity);
        return toResponse(entity, false, false);
    }

    @Transactional
    public void deleteById(Long id) {
        enrollmentRepository.delete(findEntityById(id));
    }

    private EnrollmentEntity findEntityById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment", id));
    }

    private Enrollment toResponse(EnrollmentEntity entity, boolean expandStudent, boolean expandCourse) {
        Enrollment response = enrollmentMapper.toResponse(entity);
        response.setStudent(studentReference(entity.getStudent(), expandStudent));
        response.setCourse(courseReference(entity.getCourse(), expandCourse));
        return response;
    }

    private StudentRefOrValue studentReference(StudentEntity student, boolean expanded) {
        URI href = URI.create("/api/students/" + student.getId());
        if (!expanded) {
            return new StudentRefOrValue(student.getId(), href);
        }
        StudentRefOrValue value = studentMapper.toRefOrValue(student);
        value.setHref(href);
        return value;
    }

    private CourseRefOrValue courseReference(CourseEntity course, boolean expanded) {
        URI href = URI.create("/api/courses/" + course.getId());
        if (!expanded) {
            return new CourseRefOrValue(course.getId(), href);
        }
        CourseRefOrValue value = courseMapper.toRefOrValue(course);
        value.setHref(href);
        return value;
    }

    private boolean expands(Set<EnrollmentExpansion> expand, EnrollmentExpansion value) {
        return expand != null && expand.contains(value);
    }
}
