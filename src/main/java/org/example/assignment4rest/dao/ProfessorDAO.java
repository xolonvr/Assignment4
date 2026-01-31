package org.example.assignment4rest.dao;
import org.example.assignment4rest.model.Professor;
import org.example.assignment4rest.db.DB;
import org.example.assignment4rest.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {

    public static List<Professor> getAllProfessor() {
        List<Professor> professors = new ArrayList<>();
        String sql = "SELECT professorID, name, age, department FROM professors";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Professor s = new Professor();

                s.setProfessorID(rs.getInt("professorID"));
                s.setName(rs.getString("name"));
                s.setAge(rs.getInt("age"));
                s.setDepartment(rs.getString("department"));

                professors.add(s);
            }

        } catch (Exception e) {
            System.out.println("Error loading professors: " + e.getMessage());
        }

        return professors;
    }

    public static boolean deleteProfessorById(int id) {
        String sql = "DELETE FROM professors WHERE professorID = ?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            return rows > 0; // true если удалилось

        } catch (Exception e) {
            System.out.println("❌ Error deleting professor: " + e.getMessage());
            return false;
        }
    }

    public static Professor getProfessorById(int professorID) {
        String sql = "SELECT * FROM professors WHERE professorID = ?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, professorID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Professor professor = new Professor(
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getInt("professorID"),
                        rs.getString("department")
                );
                return professor;
            }

        } catch (Exception e) {
            System.out.println("Error getting student by ID: " + e.getMessage());
        }

        return null;
    }
}

