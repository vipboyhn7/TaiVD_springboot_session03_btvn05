package db.btvn01.repository;

import db.btvn01.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class CourseRepository {
    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course(1L, "Lập trình Java Web với Spring Boot", "Active", 1L));
        courses.add(new Course(2L, "Phát triển ứng dụng Vue.js", "Active", 2L));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Optional<Course> findById(long id) {
        return courses.stream()
                .filter(c -> Objects.equals(c.getId(), id))
                .findFirst();
    }

    public Course create(Course course) {
        courses.add(course);
        return course;
    }

    public Course update(long id, Course updated) {
        Course existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));

        existing.setTitle(updated.getTitle());
        existing.setStatus(updated.getStatus());
        existing.setInstructorId(updated.getInstructorId());
        return existing;
    }

    public Course deleteById(long id) {
        Course existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));

        courses.remove(existing);
        return existing;
    }
}