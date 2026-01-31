package org.example.assignment4rest.controller;

import org.example.assignment4rest.dao.ProfessorDAO;
import org.example.assignment4rest.model.Professor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professors")
public class ProfessorController {

    @GetMapping
    public List<Professor> getAll() {
        return ProfessorDAO.getAllProfessor();
    }

    @GetMapping("/{id}")
    public Professor getById(@PathVariable int id) {
        return ProfessorDAO.getProfessorById(id);
    }
}