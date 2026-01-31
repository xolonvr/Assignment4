package org.example.assignment4rest.model;
import org.example.assignment4rest.db.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Staff extends Person {
    private int staffID;
    private String role;

    public Staff(String name, int age, int staffID, String role) {
        super(name, age);
        this.staffID = staffID;
        this.role = role;
    }

    public Staff() {

    }

    public int getStaffID(){
        return this.staffID;
    }
    public String getRole(){
        return this.role;
    }

    public void setStaffID(int staffID) {
        this.staffID = staffID;
    }
    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public void displayInfo() {
        System.out.println(String.format("StaffID: %d", this.staffID));
        super.displayInfo();
        System.out.println(String.format("Role: %s", this.role));

    }

    public void saveToDB() {
        String sql = "INSERT INTO staff(staffID, name, age, role) VALUES (?, ?, ?, ?)";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, staffID);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, role);

            ps.executeUpdate();
            System.out.println("Student saved to DB");

        } catch (Exception e) {
            System.out.println("Error saving student: " + e.getMessage());
        }
    }
}
