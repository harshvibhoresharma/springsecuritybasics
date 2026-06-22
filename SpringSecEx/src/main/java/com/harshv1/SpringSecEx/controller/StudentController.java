package com.harshv1.SpringSecEx.controller;


import com.harshv1.SpringSecEx.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
@RestController
public class StudentController {
    ArrayList<Student> students = new ArrayList<>(List.of(
            new Student(1,"Harsh",100),
            new Student(2,"Dvm",100),
            new Student(3,"Arnav",100),
            new Student(4,"Ansh",0)
    ));
    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }
    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student){
        students.add(student);
        return student;
    }
}
