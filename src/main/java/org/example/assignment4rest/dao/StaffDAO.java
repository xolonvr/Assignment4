package org.example.assignment4rest.dao;
import org.example.assignment4rest.model.Staff;
import org.example.assignment4rest.db.DB;
import org.example.assignment4rest.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StaffDAO {

    public static List<Staff> getAllStaff() {
        List<Staff> staff = new ArrayList<>();
        String sql = "SELECT staffID, name, age, role FROM staff";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Staff s = new Staff();

                s.setStaffID(rs.getInt("staffID"));
                s.setName(rs.getString("name"));
                s.setAge(rs.getInt("age"));
                s.setRole(rs.getString("role"));

                staff.add(s);
            }

        } catch (Exception e) {
            System.out.println("Error loading staff: " + e.getMessage());
        }

        return staff;
    }

    public static boolean deleteStaffById(int id) {
        String sql = "DELETE FROM staff WHERE staffID = ?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.out.println("❌ Error deleting staff: " + e.getMessage());
            return false;
        }
    }

    public static Staff getStaffById(int staffID) {
        String sql = "SELECT * FROM staff WHERE studentID = ?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, staffID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Staff staff = new Staff(
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getInt("staffID"),
                        rs.getString("role")
                );
                return staff;
            }

        } catch (Exception e) {
            System.out.println("Error getting student by ID: " + e.getMessage());
        }

        return null;
    }
}
