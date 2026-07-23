package com.abhinav.jpa_project.controller;

import com.abhinav.jpa_project.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Changed to GetMapping to make it extremely easy to trigger via browser
    @GetMapping("/{id}/{name}")
    public String updateStudentName(@PathVariable int id, @PathVariable String name) {
        studentService.updateStudentName(id, name);
        return "Student name updated to: " + name;
    }
}
