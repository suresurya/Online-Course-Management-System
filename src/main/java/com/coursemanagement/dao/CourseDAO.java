package com.coursemanagement.dao;

import com.coursemanagement.entity.Course;
import com.coursemanagement.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    
    // Add new course
    public Long addCourse(Course course) throws SQLException {
        String sql = "INSERT INTO courses (title, instructor, description, capacity) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, course.getTitle());
            pstmt.setString(2, course.getInstructor());
            pstmt.setString(3, course.getDescription());
            pstmt.setInt(4, course.getCapacity());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating course failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getLong(1);
                } else {
                    throw new SQLException("Creating course failed, no ID obtained.");
                }
            }
        }
    }
    
    // Get course by ID
    public Course getCourseById(Long id) throws SQLException {
        String sql = "SELECT * FROM courses WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Course course = new Course();
                    course.setId(rs.getLong("id"));
                    course.setTitle(rs.getString("title"));
                    course.setInstructor(rs.getString("instructor"));
                    course.setDescription(rs.getString("description"));
                    course.setCapacity(rs.getInt("capacity"));
                    
                    // Get enrollment count
                    int enrollmentCount = getEnrollmentCount(id);
                    // Set enrollments list size (for compatibility)
                    for (int i = 0; i < enrollmentCount; i++) {
                        course.getEnrollments().add(null); // Dummy entries for count
                    }
                    
                    return course;
                }
            }
        }
        return null;
    }
    
    // Get all courses
    public List<Course> getAllCourses() throws SQLException {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Course course = new Course();
                course.setId(rs.getLong("id"));
                course.setTitle(rs.getString("title"));
                course.setInstructor(rs.getString("instructor"));
                course.setDescription(rs.getString("description"));
                course.setCapacity(rs.getInt("capacity"));
                
                // Get enrollment count
                int enrollmentCount = getEnrollmentCount(course.getId());
                // Set enrollments list size (for compatibility)
                for (int i = 0; i < enrollmentCount; i++) {
                    course.getEnrollments().add(null); // Dummy entries for count
                }
                
                courses.add(course);
            }
        }
        return courses;
    }
    
    // Get courses at full capacity
    public List<Course> getFullCapacityCourses() throws SQLException {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT c.*, COUNT(e.id) as enrolled_count " +
                     "FROM courses c " +
                     "LEFT JOIN enrollments e ON c.id = e.course_id " +
                     "GROUP BY c.id " +
                     "HAVING enrolled_count >= c.capacity";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Course course = new Course();
                course.setId(rs.getLong("id"));
                course.setTitle(rs.getString("title"));
                course.setInstructor(rs.getString("instructor"));
                course.setDescription(rs.getString("description"));
                course.setCapacity(rs.getInt("capacity"));
                
                int enrollmentCount = rs.getInt("enrolled_count");
                for (int i = 0; i < enrollmentCount; i++) {
                    course.getEnrollments().add(null);
                }
                
                courses.add(course);
            }
        }
        return courses;
    }
    
    // Get enrollment count for a course
    private int getEnrollmentCount(Long courseId) throws SQLException {
        String sql = "SELECT COUNT(*) as count FROM enrollments WHERE course_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, courseId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("count");
                }
            }
        }
        return 0;
    }
    
    // Update course
    public void updateCourse(Course course) throws SQLException {
        String sql = "UPDATE courses SET title = ?, instructor = ?, description = ?, capacity = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, course.getTitle());
            pstmt.setString(2, course.getInstructor());
            pstmt.setString(3, course.getDescription());
            pstmt.setInt(4, course.getCapacity());
            pstmt.setLong(5, course.getId());
            
            pstmt.executeUpdate();
        }
    }
    
    // Delete course
    public void deleteCourse(Long id) throws SQLException {
        String sql = "DELETE FROM courses WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        }
    }
}
