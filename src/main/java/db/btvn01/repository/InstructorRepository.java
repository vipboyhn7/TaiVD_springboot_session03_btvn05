package db.btvn01.repository;

import db.btvn01.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class InstructorRepository {
    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {
        instructors.add(new Instructor(1L, "Nguyen Thuy Hang", "hangnt@fe.edu.vn"));
        instructors.add(new Instructor(2L, "Tran Tuan Anh", "anhtt@fe.edu.vn"));
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Optional<Instructor> findById(long id) {
        return instructors.stream()
                .filter(i -> Objects.equals(i.getId(), id))
                .findFirst();
    }

    public Instructor create(Instructor instructor) {
        instructors.add(instructor);
        return instructor;
    }

    public Instructor update(long id, Instructor updated) {
        Instructor existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + id));

        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        return existing;
    }

    public Instructor deleteById(long id) {
        Instructor existing = findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + id));

        instructors.remove(existing);
        return existing;
    }
}