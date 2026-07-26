package com.fullstack.backend.controller;

import com.fullstack.backend.entity.Student;
import com.fullstack.backend.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Create
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // Read All
    @GetMapping("/students")
    public List<Student> getStudents() {
        return studentService.getAllStudents();
    }

    // Read One
    @GetMapping("/students/{id}")
    public Student getStudent(@PathVariable Long id) {
        return studentService.getStudent(id);
    }

    // Update
    @PutMapping("/students/{id}")
    public Student updateStudent(@RequestBody Student newStudent,
                                 @PathVariable Long id) {
        return studentService.updateStudent(newStudent, id);
    }

    // Delete
    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable Long id) {
        return studentService.deleteStudent(id);
    }
}