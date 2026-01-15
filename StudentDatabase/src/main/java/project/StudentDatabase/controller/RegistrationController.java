// File: src/main/java/project/StudentDatabase/controller/RegistrationController.java
package project.StudentDatabase.controller;

import project.StudentDatabase.entity.Student;
import project.StudentDatabase.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistrationController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String showRegistrationPage() {
        return "redirect:/register.html";
    }

    @PostMapping("/register")
    public String registerStudent(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String password
    ) {
        if (studentRepository.existsByEmail(email)) {
            return "redirect:/register.html?error=Email already registered";
        }

        Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        student.setPhone(phone);
        student.setStatus("Active");
        student.setPassword(passwordEncoder.encode(password));
        student.setStudentClass("10-A");
        student.setMathMarks(0);
        student.setScienceMarks(0);
        student.setEnglishMarks(0);
        student.setComputerMarks(0);
        student.setFeesPaid(false);

        studentRepository.save(student);
        return "redirect:/student-login.html?success=Registration successful!";
    }
}