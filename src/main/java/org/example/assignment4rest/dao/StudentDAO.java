package org.example.assignment4rest.dao;
import org.example.assignment4rest.model.Student;
import org.example.assignment4rest.db.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public static List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT studentID, name, age, major FROM students";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student();

                s.setStudentID(rs.getInt("studentID"));
                s.setName(rs.getString("name"));
                s.setAge(rs.getInt("age"));
                s.setMajor(rs.getString("major"));

                students.add(s);
            }

        } catch (Exception e) {
            System.out.println("❌ Error loading students: " + e.getMessage());
        }

        return students;
    }

    public static boolean deleteStudentById(int id) {
        String sql = "DELETE FROM students WHERE studentID = ?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate(); // сколько строк удалилось

            return rows > 0;

        } catch (Exception e) {
            System.out.println("❌ Error deleting student: " + e.getMessage());
            return false;
        }
    }

    public static Student getStudentById(int studentID) {
        String sql = "SELECT * FROM students WHERE studentID = ?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Student student = new Student(
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getInt("studentID"),
                        rs.getString("major")
                );
                return student;
            }

        } catch (Exception e) {
            System.out.println("Error getting student by ID: " + e.getMessage());
        }

        return null;
    }
}
