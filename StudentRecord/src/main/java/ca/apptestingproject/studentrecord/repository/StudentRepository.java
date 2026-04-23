package ca.apptestingproject.studentrecord.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import ca.apptestingproject.studentrecord.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // This helps us search by first name or last name
    List<Student> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);
}