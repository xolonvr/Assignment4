package org.example.assignment4rest.controller;

import org.example.assignment4rest.model.Student;
import org.example.assignment4rest.dao.StudentDAO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @GetMapping
    public List<Student> getAllStudents() {
        return StudentDAO.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {
        return StudentDAO.getStudentById(id);
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        student.saveToDB();
        return "Student added";
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        boolean deleted = StudentDAO.deleteStudentById(id);
        return deleted ? "Deleted" : "Not found";
    }
}