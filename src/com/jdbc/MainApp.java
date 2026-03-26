package com.jdbc;
public class MainApp {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        // CREATE - Add students
        dao.addStudent(1, "rohit", "rohit@example.com");
        dao.addStudent(2, "varun", "varun@example.com");

        // READ - Get student by ID
        dao.getStudentById(1);

        // READ - Get all students
        dao.getAllStudents();

        // UPDATE - Update student email
        dao.updateStudentEmail(1, "rohit_new@example.com");

        // READ - Verify update
        dao.getStudentById(1);

        // DELETE - Delete student
        dao.deleteStudent(2);

        // READ - Verify deletion
        dao.getAllStudents();
    }
}