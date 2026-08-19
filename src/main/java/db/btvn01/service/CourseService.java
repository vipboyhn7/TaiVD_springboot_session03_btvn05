package db.btvn01.service;

import db.btvn01.model.Course;
import db.btvn01.repository.CourseRepository;
import db.btvn01.repository.InstructorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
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

    public Course createCourse(Course course) {
        // Kiểm tra Instructor tồn tại
        instructorRepository.findById(course.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + course.getInstructorId()));

        return courseRepository.create(course);
    }

    public Course updateCourse(long id, Course course) {
        // Kiểm tra Instructor tồn tại
        instructorRepository.findById(course.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + course.getInstructorId()));

        return courseRepository.update(id, course);
    }

    public Course deleteCourseById(long id) {
        return courseRepository.deleteById(id);
    }
}