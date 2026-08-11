package com.example.studentmanagement;

import com.example.studentmanagement.api.EnrollmentsApi;
import com.example.studentmanagement.entity.EnrollmentEntity;
import com.example.studentmanagement.model.EnrollmentCreate;
import com.example.studentmanagement.model.EnrollmentExpansion;
import com.example.studentmanagement.model.EnrollmentStatus;
import com.example.studentmanagement.model.EnrollmentUpdate;
import com.example.studentmanagement.repository.EnrollmentRepository;
import com.example.studentmanagement.service.EnrollmentService;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "spring.jpa.properties.hibernate.generate_statistics=true")
@Transactional
class Phase2IntegrationTests {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void generatedEnrollmentApiHasNoPutReplacementOperation() {
        assertThat(Arrays.stream(EnrollmentsApi.class.getMethods())
                .map(method -> method.getName()))
                .doesNotContain("replaceEnrollment");
    }

    @Test
    void compactResponseContainsOnlyLinkedReferences() throws Exception {
        mockMvc.perform(get("/api/enrollments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].student.id").value(1))
                .andExpect(jsonPath("$[0].student.href").value("/api/students/1"))
                .andExpect(jsonPath("$[0].student.firstName").doesNotExist())
                .andExpect(jsonPath("$[0].course.id").value(1))
                .andExpect(jsonPath("$[0].course.href").value("/api/courses/1"))
                .andExpect(jsonPath("$[0].course.description").doesNotExist())
                .andExpect(jsonPath("$[0].course.code").doesNotExist());
    }

    @Test
    void studentAndCourseCanBeExpandedIndependentlyOrTogether() throws Exception {
        mockMvc.perform(get("/api/enrollments").queryParam("expand", "student"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].student.firstName").value("Mariam"))
                .andExpect(jsonPath("$[0].course.code").doesNotExist());

        mockMvc.perform(get("/api/enrollments").queryParam("expand", "course"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].student.firstName").doesNotExist())
                .andExpect(jsonPath("$[0].course.code").value("JAVA-101"));

        mockMvc.perform(get("/api/enrollments").queryParam("expand", "student,course"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].student.firstName").value("Mariam"))
                .andExpect(jsonPath("$[0].course.code").value("JAVA-101"));
    }

    @Test
    void getByIdExpandsStudentAndCourseByDefault() throws Exception {
        mockMvc.perform(get("/api/enrollments/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.student.firstName").value("Mariam"))
                .andExpect(jsonPath("$.student.href").value("/api/students/1"))
                .andExpect(jsonPath("$.course.code").value("JAVA-101"))
                .andExpect(jsonPath("$.course.href").value("/api/courses/1"));
    }

    @Test
    void invalidExpansionReturnsContractErrorShape() throws Exception {
        mockMvc.perform(get("/api/enrollments").queryParam("expand", "grades"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.path").value("/api/enrollments"));
    }

    @Test
    void enrollmentPutIsNotExposed() throws Exception {
        mockMvc.perform(put("/api/enrollments/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isMethodNotAllowed());
    }

    @Test
    void statusPatchCannotChangeEnrollmentRelationshipsOrTimestamp() throws Exception {
        EnrollmentEntity before = enrollmentRepository.findById(1L).orElseThrow();
        Long studentId = before.getStudent().getId();
        Long courseId = before.getCourse().getId();
        OffsetDateTime enrolledAt = before.getEnrolledAt();

        mockMvc.perform(patch("/api/enrollments/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"status":"CANCELLED","studentId":3,"courseId":3,
                                 "enrolledAt":"2030-01-01T00:00:00Z"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELLED"))
                .andExpect(jsonPath("$.student.href").value("/api/students/1"))
                .andExpect(jsonPath("$.student.firstName").doesNotExist())
                .andExpect(jsonPath("$.course.href").value("/api/courses/1"))
                .andExpect(jsonPath("$.course.code").doesNotExist());

        EnrollmentEntity after = enrollmentRepository.findById(1L).orElseThrow();
        assertThat(after.getStudent().getId()).isEqualTo(studentId);
        assertThat(after.getCourse().getId()).isEqualTo(courseId);
        assertThat(after.getEnrolledAt()).isEqualTo(enrolledAt);
    }

    @Test
    void creationPersistsBothRelationshipsAndRejectsMissingReferences() {
        EnrollmentCreate input = new EnrollmentCreate(
                1L, 3L, OffsetDateTime.parse("2026-08-11T12:00:00+02:00"), EnrollmentStatus.ENROLLED);

        Long id = enrollmentService.create(input, Set.of()).getId();
        EnrollmentEntity saved = enrollmentRepository.findById(id).orElseThrow();
        assertThat(saved.getStudent().getId()).isEqualTo(1L);
        assertThat(saved.getCourse().getId()).isEqualTo(3L);

        EnrollmentCreate missingStudent = new EnrollmentCreate(
                99L, 1L, OffsetDateTime.parse("2026-08-11T12:00:00+02:00"), EnrollmentStatus.ENROLLED);
        assertThatThrownBy(() -> enrollmentService.create(missingStudent, Set.of()))
                .hasMessageContaining("Student with id 99 was not found");
    }

    @Test
    void expandedListUsesOneFetchQueryAndAvoidsNPlusOne() {
        Statistics statistics = entityManagerFactory.unwrap(SessionFactory.class).getStatistics();
        statistics.clear();

        enrollmentService.findAll(Set.of(EnrollmentExpansion.STUDENT, EnrollmentExpansion.COURSE));

        assertThat(statistics.getPrepareStatementCount()).isEqualTo(1);
    }

    @Test
    void compactListDoesNotInitializeRelatedResources() {
        Statistics statistics = entityManagerFactory.unwrap(SessionFactory.class).getStatistics();
        statistics.clear();

        enrollmentService.findAll(Set.of());

        assertThat(statistics.getPrepareStatementCount()).isEqualTo(1);
    }

    @Test
    void updateModelChangesOnlyStatus() {
        EnrollmentEntity before = enrollmentRepository.findById(1L).orElseThrow();
        enrollmentService.updateStatus(1L, new EnrollmentUpdate(EnrollmentStatus.COMPLETED));
        assertThat(before.getStatus().name()).isEqualTo("COMPLETED");
    }
}
