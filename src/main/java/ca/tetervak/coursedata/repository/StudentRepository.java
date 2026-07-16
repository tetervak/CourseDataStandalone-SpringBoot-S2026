package ca.tetervak.coursedata.repository;

import ca.tetervak.coursedata.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
