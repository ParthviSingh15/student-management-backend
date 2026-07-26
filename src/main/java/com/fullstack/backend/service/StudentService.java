package com.fullstack.backend.service;

import com.fullstack.backend.entity.Student;
import com.fullstack.backend.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Create
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Read All
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Read One
    public Student getStudent(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // Update
    public Student updateStudent(Student newStudent, Long id) {

        Student student = studentRepository.findById(id).orElse(null);

        if (student != null) {
            student.setName(newStudent.getName());
            student.setEmail(newStudent.getEmail());
            student.setDepartment(newStudent.getDepartment());

            return studentRepository.save(student);
        }

        return null;
    }

    // Delete
    public String deleteStudent(Long id) {

        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return "Student deleted successfully!";
        }

        return "Student not found!";
    }
}