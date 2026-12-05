package db.btvn01.service;

import db.btvn01.dto.EnrollCourseRequest;
import db.btvn01.dto.EnrollmentDetail;
import db.btvn01.model.Course;
import db.btvn01.model.Enrollment;
import db.btvn01.repository.CourseRepository;
import db.btvn01.repository.EnrollmentRepository;
import db.btvn01.repository.InstructorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Enrollment findEnrollmentById(long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + id));
    }

    // Nghiệp vụ đăng ký khóa học nâng cao
    @Transactional
    public EnrollmentDetail enrollCourse(EnrollCourseRequest request) {
        // 1. Kiểm tra Course tồn tại
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new RuntimeException("Khóa học không tồn tại với ID = " + request.getCourseId()));

        // 2. Kiểm tra trạng thái Course phải là ACTIVE
        if (course.getStatus() == null || !course.getStatus().equalsIgnoreCase("ACTIVE")) {
            throw new RuntimeException("Khóa học chưa ở trạng thái ACTIVE (Trạng thái hiện tại: " + course.getStatus() + ")");
        }

        // 3. Kiểm tra Giảng viên của Course tồn tại
        instructorRepository.findById(course.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Giảng viên phụ trách khóa học không tồn tại với ID = " + course.getInstructorId()));

        // 4. Lưu Enrollment
        Enrollment enrollment = new Enrollment();
        enrollment.setStudentName(request.getStudentName());
        enrollment.setCourse(course);
        enrollmentRepository.save(enrollment);

        // 5. Trả về thông tin chi tiết qua DTO EnrollmentDetail
        return new EnrollmentDetail(enrollment.getId(), enrollment.getStudentName(), course);
    }

    @Transactional
    public Enrollment updateEnrollment(long id, Enrollment enrollment) {
        Course course = courseRepository.findById(enrollment.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + enrollment.getCourseId()));

        Enrollment existing = findEnrollmentById(id);
        existing.setStudentName(enrollment.getStudentName());
        existing.setCourse(course);
        return enrollmentRepository.save(existing);
    }

    @Transactional
    public Enrollment deleteEnrollmentById(long id) {
        Enrollment existing = findEnrollmentById(id);
        enrollmentRepository.delete(existing);
        return existing;
    }
}