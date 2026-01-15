// File: src/main/java/project/StudentDatabase/repository/StudentRepository.java
package project.StudentDatabase.repository;

import project.StudentDatabase.entity.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface StudentRepository extends MongoRepository<Student, String> {
    Optional<Student> findByEmail(String email);
    boolean existsByEmail(String email);
}