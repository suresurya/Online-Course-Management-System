package com.coursemanagement.dao;

import com.coursemanagement.entity.Student;
import com.coursemanagement.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    
    // Add new student
    public Long addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (name, email, enrollment_date) VALUES (?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setDate(3, Date.valueOf(student.getEnrollmentDate()));
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating student failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getLong(1);
                } else {
                    throw new SQLException("Creating student failed, no ID obtained.");
                }
            }
        }
    }
    
    // Get student by ID
    public Student getStudentById(Long id) throws SQLException {
        String sql = "SELECT * FROM students WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Student student = new Student();
                    student.setId(rs.getLong("id"));
                    student.setName(rs.getString("name"));
                    student.setEmail(rs.getString("email"));
                    Date enrollmentDate = rs.getDate("enrollment_date");
                    if (enrollmentDate != null) {
                        student.setEnrollmentDate(enrollmentDate.toLocalDate());
                    }
                    return student;
                }
            }
        }
        return null;
    }
    
    // Get student by email
    public Student getStudentByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM students WHERE email = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Student student = new Student();
                    student.setId(rs.getLong("id"));
                    student.setName(rs.getString("name"));
                    student.setEmail(rs.getString("email"));
                    Date enrollmentDate = rs.getDate("enrollment_date");
                    if (enrollmentDate != null) {
                        student.setEnrollmentDate(enrollmentDate.toLocalDate());
                    }
                    return student;
                }
            }
        }
        return null;
    }
    
    // Get all students
    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getLong("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                Date enrollmentDate = rs.getDate("enrollment_date");
                if (enrollmentDate != null) {
                    student.setEnrollmentDate(enrollmentDate.toLocalDate());
                }
                students.add(student);
            }
        }
        return students;
    }
    
    // Update student
    public void updateStudent(Student student) throws SQLException {
        String sql = "UPDATE students SET name = ?, email = ?, enrollment_date = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setDate(3, Date.valueOf(student.getEnrollmentDate()));
            pstmt.setLong(4, student.getId());
            
            pstmt.executeUpdate();
        }
    }
    
    // Delete student
    public void deleteStudent(Long id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        }
    }
}
