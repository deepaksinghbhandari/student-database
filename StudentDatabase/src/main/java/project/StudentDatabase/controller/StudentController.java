package project.StudentDatabase.controller;

import project.StudentDatabase.entity.Student;
import project.StudentDatabase.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.Optional;
import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // API Endpoints
    @GetMapping("/api/students")
    @ResponseBody
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/api/students/{id}")
    @ResponseBody
    public ResponseEntity<Student> getStudent(@PathVariable String id) {
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Page Endpoints
    @GetMapping("/student-login")
    public String showLoginPage() {
        return "redirect:/student-login.html";
    }

    @GetMapping("/students")
    public String showStudentsList() {
        return "redirect:/students-list.html";
    }

    // Edit Page Endpoint
    @GetMapping("/student/edit/{id}")
    public String showEditStudentPage(@PathVariable String id) {
        Optional<Student> studentOpt = studentRepository.findById(id);
        if (studentOpt.isPresent()) {
            return "redirect:/student-edit.html?id=" + id;
        }
        return "redirect:/students-list.html?error=Student not found";
    }

    // Action Endpoints
    @PostMapping("/student-login")
    public String loginStudent(@RequestParam String email, @RequestParam String password) {
        Optional<Student> studentOpt = studentRepository.findByEmail(email);
        if (studentOpt.isPresent() && passwordEncoder.matches(password, studentOpt.get().getPassword())) {
            return "redirect:/student-dashboard.html?id=" + studentOpt.get().getId();
        }
        return "redirect:/student-login.html?error=Invalid Credentials";
    }

    @PostMapping("/student/update/{id}")
    public String updateStudent(
            @PathVariable String id,
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String studentClass,
            @RequestParam int mathMarks,
            @RequestParam int scienceMarks,
            @RequestParam int englishMarks,
            @RequestParam int computerMarks,
            @RequestParam String status,
            @RequestParam(required = false, defaultValue = "false") boolean feesPaid
    ) {
        Optional<Student> studentOpt = studentRepository.findById(id);
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            student.setName(name);
            student.setEmail(email);
            student.setPhone(phone);
            student.setStudentClass(studentClass);
            student.setMathMarks(mathMarks);
            student.setScienceMarks(scienceMarks);
            student.setEnglishMarks(englishMarks);
            student.setComputerMarks(computerMarks);
            student.setStatus(status);
            student.setFeesPaid(feesPaid);
            studentRepository.save(student);
            return "redirect:/students-list.html?success=Student updated successfully";
        }
        return "redirect:/students-list.html?error=Student not found";
    }

    // FIXED: Only ONE delete endpoint
    @RequestMapping(value = "/student/delete/{id}", method = {RequestMethod.GET, RequestMethod.POST})
    public String deleteStudent(@PathVariable String id) {
        studentRepository.deleteById(id);
        return "redirect:/students-list.html?success=Student deleted successfully";
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/Home.html";
    }
}