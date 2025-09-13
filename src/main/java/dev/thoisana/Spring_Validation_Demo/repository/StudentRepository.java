package dev.thoisana.Spring_Validation_Demo.repository;

import dev.thoisana.Spring_Validation_Demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
