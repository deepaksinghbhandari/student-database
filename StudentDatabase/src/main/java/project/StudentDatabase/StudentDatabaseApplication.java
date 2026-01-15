package project.StudentDatabase;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import project.StudentDatabase.repository.StudentRepository;

@SpringBootApplication
public class StudentDatabaseApplication implements CommandLineRunner {

    @Autowired
    private StudentRepository studentRepository;

    public static void main(String[] args) {
        SpringApplication.run(StudentDatabaseApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Trying to fetch students from DB...");
        long count = studentRepository.count();
        System.out.println("MongoDB Connection Test: Found " + count + " students");
        System.out.print("website is running on the port http://localhost:8080/");
    }
}
