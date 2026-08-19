package db.btvn01.repository;

import db.btvn01.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class EnrollmentRepository {
    private final List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(1L, "Vuong Dac Tai", 1L));
        enrollments.add(new Enrollment(2L, "Pham Duc Toan", 1L));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }

    public Optional<Enrollment> findById(long id) {
        return enrollments.stream()
                .filter(e -> Objects.equals(e.getId(), id))
                .findFirst();
    }

    public Enrollment create(Enrollment enrollment) {
        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment update(long id, Enrollment updated) {
        Enrollment existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + id));

        existing.setStudentName(updated.getStudentName());
        existing.setCourseId(updated.getCourseId());
        return existing;
    }

    public Enrollment deleteById(long id) {
        Enrollment existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + id));

        enrollments.remove(existing);
        return existing;
    }
}