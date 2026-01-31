package org.example.assignment4rest.controller;

import org.example.assignment4rest.dao.StaffDAO;
import org.example.assignment4rest.model.Staff;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    @GetMapping
    public List<Staff> getAllStaff() {
        return StaffDAO.getAllStaff();
    }

    @GetMapping("/{id}")
    public Staff getStaff(@PathVariable int id) {
        return StaffDAO.getStaffById(id);
    }
}