package db.btvn01.service;

import db.btvn01.model.Course;
import db.btvn01.model.Instructor;
import db.btvn01.repository.CourseRepository;
import db.btvn01.repository.InstructorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course findCourseById(long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
    }

    @Transactional
    public Course createCourse(Course course) {
        course.setInstructor(findInstructor(course.getInstructorId()));
        return courseRepository.save(course);
    }

    public Course updateCourse(long id, Course course) {
        Instructor instructor = findInstructor(course.getInstructorId());
        Course existing = findCourseById(id);
        existing.setTitle(course.getTitle());
        existing.setStatus(course.getStatus());
        existing.setInstructor(instructor);
        return courseRepository.save(existing);
    }

    public Course deleteCourseById(long id) {
        Course existing = findCourseById(id);
        courseRepository.delete(existing);
        return existing;
    }

    private Instructor findInstructor(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + id));
    }
}