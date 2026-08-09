INSERT INTO students (first_name, last_name, email, date_of_birth, active)
VALUES ('Mariam', 'Hassan', 'mariam.hassan@example.com', '2001-04-12', TRUE),
       ('Omar', 'Ali', 'omar.ali@example.com', '2000-09-23', TRUE),
       ('Nour', 'Ibrahim', 'nour.ibrahim@example.com', '2002-01-08', FALSE);

INSERT INTO courses (code, title, description, credits, fee, level, published)
VALUES ('JAVA-101', 'Java Fundamentals', 'Introduction to Java and object-oriented programming', 3, 1200.00, 'BEGINNER', TRUE),
       ('SPRING-201', 'Spring Boot REST APIs', 'Building RESTful services with Spring Boot', 4, 1800.00, 'INTERMEDIATE', TRUE),
       ('DB-101', 'Database Basics', 'Relational data modeling and SQL', 3, 1000.00, 'BEGINNER', FALSE);

INSERT INTO enrollments (student_id, course_id, enrolled_at, status)
VALUES (1, 1, '2026-08-01T09:00:00+02:00', 'ENROLLED'),
       (1, 2, '2026-08-02T10:30:00+02:00', 'ENROLLED'),
       (2, 1, '2026-08-03T11:00:00+02:00', 'COMPLETED');
