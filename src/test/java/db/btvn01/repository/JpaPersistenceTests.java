package db.btvn01.repository;

import db.btvn01.model.Course;
import db.btvn01.model.Enrollment;
import db.btvn01.model.Instructor;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class JpaPersistenceTests {
    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void persistsEntitiesAndTheirRelationships() {
        Instructor instructor = new Instructor();
        instructor.setName("Test Instructor");
        instructor.setEmail("instructor@example.com");
        instructor = instructorRepository.saveAndFlush(instructor);

        Course course = new Course();
        course.setTitle("Test Course");
        course.setStatus("ACTIVE");
        course.setInstructor(instructor);
        course = courseRepository.saveAndFlush(course);

        Enrollment enrollment = new Enrollment();
        enrollment.setStudentName("Test Student");
        enrollment.setCourse(course);
        enrollment = enrollmentRepository.saveAndFlush(enrollment);

        Long instructorId = instructor.getId();
        Long courseId = course.getId();
        Long enrollmentId = enrollment.getId();
        entityManager.clear();

        assertThat(instructorRepository.findById(instructorId)).isPresent();
        assertThat(courseRepository.findById(courseId).orElseThrow().getInstructorId())
                .isEqualTo(instructorId);
        assertThat(enrollmentRepository.findById(enrollmentId).orElseThrow().getCourseId())
                .isEqualTo(courseId);
    }
}
