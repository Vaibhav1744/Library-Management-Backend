package com.app.librarymanagement.controller;
import com.app.librarymanagement.Service.StudentService;
import com.app.librarymanagement.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/add")
    public String addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return studentService.findStudent(id);
    }

    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentService.findAll();
    }

    @PutMapping("/update-mobile/{id}")
    public Student updateMobile(
            @PathVariable int id,
            @RequestParam String mobile
    ) {
        return studentService.updateMobile(mobile, id);
    }
}

