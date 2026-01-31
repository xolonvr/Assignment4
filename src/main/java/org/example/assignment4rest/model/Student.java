package org.example.assignment4rest.model;
import org.example.assignment4rest.db.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Student extends Person{
    private int studentID;
    private String major;

    public Student(String name, int age, int studentID, String major) {
        super(name, age);
        this.studentID = studentID;
        this.major = major;
    }

    public Student() {

    }

    public int getStudentID() {
        return this.studentID;
    }
    public String getMajor() {
        return this.major;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }
    public void setMajor(String major){
        this.major = major;
    }

    @Override
    public void displayInfo() {
        System.out.println(String.format("StudentID: %d", this.studentID));
        super.displayInfo();
        System.out.println(String.format("Major: %s", this.major));
    }

    public void saveToDB() {
        String sql = "INSERT INTO students(studentID, name, age, major) VALUES (?, ?, ?, ?)";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentID);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, major);

            ps.executeUpdate();
            System.out.println("Student saved to DB");

        } catch (Exception e) {
            System.out.println("Error saving student: " + e.getMessage());
        }
    }
}

