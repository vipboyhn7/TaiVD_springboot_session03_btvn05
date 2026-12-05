package db.btvn01.service;

import db.btvn01.model.Instructor;
import db.btvn01.repository.InstructorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InstructorService {
    private final InstructorRepository instructorRepository;

    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

    public Instructor findInstructorById(long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + id));
    }

    @Transactional
    public Instructor createInstructor(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    @Transactional
    public Instructor updateInstructor(long id, Instructor instructor) {
        Instructor existing = findInstructorById(id);
        existing.setName(instructor.getName());
        existing.setEmail(instructor.getEmail());
        return instructorRepository.save(existing);
    }

    @Transactional
    public Instructor deleteInstructorById(long id) {
        Instructor existing = findInstructorById(id);
        instructorRepository.delete(existing);
        return existing;
    }
}