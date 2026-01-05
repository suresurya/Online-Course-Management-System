package com.coursemanagement.dao;

import com.coursemanagement.entity.Course;
import com.coursemanagement.entity.Enrollment;
import com.coursemanagement.entity.Student;
import com.coursemanagement.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {
    
    // Add enrollment
    public Long addEnrollment(Enrollment enrollment) throws SQLException {
        String sql = "INSERT INTO enrollments (course_id, student_id, enrollment_date) VALUES (?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setLong(1, enrollment.getCourse().getId());
            pstmt.setLong(2, enrollment.getStudent().getId());
            pstmt.setDate(3, Date.valueOf(enrollment.getEnrollmentDate()));
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating enrollment failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getLong(1);
                } else {
                    throw new SQLException("Creating enrollment failed, no ID obtained.");
                }
            }
        }
    }
    
    // Get enrollment by ID
    public Enrollment getEnrollmentById(Long id) throws SQLException {
        String sql = "SELECT e.*, c.title as course_title, c.instructor, s.name as student_name, s.email " +
                     "FROM enrollments e " +
                     "JOIN courses c ON e.course_id = c.id " +
                     "JOIN students s ON e.student_id = s.id " +
                     "WHERE e.id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Enrollment enrollment = new Enrollment();
                    enrollment.setId(rs.getLong("id"));
                    
                    Course course = new Course();
                    course.setId(rs.getLong("course_id"));
                    course.setTitle(rs.getString("course_title"));
                    enrollment.setCourse(course);
                    
                    Student student = new Student();
                    student.setId(rs.getLong("student_id"));
                    student.setName(rs.getString("student_name"));
                    student.setEmail(rs.getString("email"));
                    enrollment.setStudent(student);
                    
                    Date enrollmentDate = rs.getDate("enrollment_date");
                    if (enrollmentDate != null) {
                        enrollment.setEnrollmentDate(enrollmentDate.toLocalDate());
                    }
                    
                    return enrollment;
                }
            }
        }
        return null;
    }
    
    // Get enrollments by course
    public List<Enrollment> getEnrollmentsByCourse(Course course) throws SQLException {
        List<Enrollment> enrollments = new ArrayList<>();
        String sql = "SELECT e.*, s.name as student_name, s.email, s.enrollment_date as student_enrollment_date " +
                     "FROM enrollments e " +
                     "JOIN students s ON e.student_id = s.id " +
                     "WHERE e.course_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, course.getId());
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Enrollment enrollment = new Enrollment();
                    enrollment.setId(rs.getLong("id"));
                    enrollment.setCourse(course);
                    
                    Student student = new Student();
                    student.setId(rs.getLong("student_id"));
                    student.setName(rs.getString("student_name"));
                    student.setEmail(rs.getString("email"));
                    Date studentEnrollmentDate = rs.getDate("student_enrollment_date");
                    if (studentEnrollmentDate != null) {
                        student.setEnrollmentDate(studentEnrollmentDate.toLocalDate());
                    }
                    enrollment.setStudent(student);
                    
                    Date enrollmentDate = rs.getDate("enrollment_date");
                    if (enrollmentDate != null) {
                        enrollment.setEnrollmentDate(enrollmentDate.toLocalDate());
                    }
                    
                    enrollments.add(enrollment);
                }
            }
        }
        return enrollments;
    }
    
    // Get enrollments by student
    public List<Enrollment> getEnrollmentsByStudent(Student student) throws SQLException {
        List<Enrollment> enrollments = new ArrayList<>();
        String sql = "SELECT e.*, c.title as course_title, c.instructor, c.description, c.capacity " +
                     "FROM enrollments e " +
                     "JOIN courses c ON e.course_id = c.id " +
                     "WHERE e.student_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, student.getId());
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Enrollment enrollment = new Enrollment();
                    enrollment.setId(rs.getLong("id"));
                    enrollment.setStudent(student);
                    
                    Course course = new Course();
                    course.setId(rs.getLong("course_id"));
                    course.setTitle(rs.getString("course_title"));
                    course.setInstructor(rs.getString("instructor"));
                    course.setDescription(rs.getString("description"));
                    course.setCapacity(rs.getInt("capacity"));
                    enrollment.setCourse(course);
                    
                    Date enrollmentDate = rs.getDate("enrollment_date");
                    if (enrollmentDate != null) {
                        enrollment.setEnrollmentDate(enrollmentDate.toLocalDate());
                    }
                    
                    enrollments.add(enrollment);
                }
            }
        }
        return enrollments;
    }
    
    // Check if enrollment exists
    public boolean enrollmentExists(Course course, Student student) throws SQLException {
        String sql = "SELECT COUNT(*) as count FROM enrollments WHERE course_id = ? AND student_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, course.getId());
            pstmt.setLong(2, student.getId());
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("count") > 0;
                }
            }
        }
        return false;
    }
    
    // Delete enrollment
    public void deleteEnrollment(Long id) throws SQLException {
        String sql = "DELETE FROM enrollments WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        }
    }
}
