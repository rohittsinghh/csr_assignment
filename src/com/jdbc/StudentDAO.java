package com.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {
    private String url = "jdbc:mysql://localhost:3306/school_db";
    private String username = "root";
    private String password = "root123";
    
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
    
    // CREATE -adding new studentt
    public void addStudent(int id, String name, String email) {
        String sql = "INSERT INTO student (id, name, email) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setString(3, email);
            pstmt.executeUpdate();
            System.out.println("Student added successfully");
        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
        }
    }
    
    // READ function- Get student by id
    public void getStudentById(int id) {
        String sql = "SELECT * FROM student WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + 
                                 ", Name: " + rs.getString("name") + 
                                 ", Email: " + rs.getString("email"));
            } else {
                System.out.println("Student not found with ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching student: " + e.getMessage());
        }
    }
    // READ function  - Get all students information 
    public void getAllStudents() {
        String sql = "SELECT * FROM student";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            System.out.println("All Students:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + 
                                 ", Name: " + rs.getString("name") + 
                                 ", Email: " + rs.getString("email"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all students: " + e.getMessage());
        }
    }
    
    // UPDATE function - Update student email
    public void updateStudentEmail(int id, String newEmail) {
        String sql = "UPDATE student SET email = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newEmail);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
            System.out.println("Email updated successfully");
        } catch (SQLException e) {
            System.err.println("Error updating email: " + e.getMessage());
        }
    }
    
    // DELETE function - Delete student 
    public void deleteStudent(int id) {
        String sql = "DELETE FROM student WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Student deleted successfully");
        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
        }
    }
}