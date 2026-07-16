package ca.tetervak.coursedata.repository;

import ca.tetervak.coursedata.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, String> {
}
