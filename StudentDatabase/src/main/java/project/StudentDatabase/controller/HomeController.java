// File: src/main/java/project/StudentDatabase/controller/HomeController.java
package project.StudentDatabase.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "redirect:/Home.html";
    }
}