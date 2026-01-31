package org.example.assignment4rest.model;
import org.example.assignment4rest.db.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Professor extends Person {
    private int professorID;
    private String department;

    public Professor(String name, int age, int professorID, String department) {
        super(name, age);
        this.professorID = professorID;
        this.department = department;
    }

    public Professor() {

    }

    public int getProfessorID() {
        return this.professorID;
    }
    public String getDepartment() {
        return this.department;
    }

    public void setProfessorID(int professorID) {
        this.professorID = professorID;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public void displayInfo() {
        System.out.println(String.format("ProfessorID: %d", this.professorID));
        super.displayInfo();
        System.out.println(String.format("Department: %s", this.department));

    }

    public void saveToDB() {
        String sql = "INSERT INTO professors(professorID, name, age, department) VALUES (?, ?, ?, ?)";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, professorID);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, department);

            ps.executeUpdate();
            System.out.println("Professor saved to DB");

        } catch (Exception e) {
            System.out.println("Error saving professor: " + e.getMessage());
        }
    }
}

