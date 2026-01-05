package com.coursemanagement.service;

import com.coursemanagement.dao.CourseDAO;
import com.coursemanagement.dao.EnrollmentDAO;
import com.coursemanagement.dao.StudentDAO;
import com.coursemanagement.entity.Course;
import com.coursemanagement.entity.Enrollment;
import com.coursemanagement.entity.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class CourseService {
    private CourseDAO courseDAO;
    private StudentDAO studentDAO;
    private EnrollmentDAO enrollmentDAO;
    
    public CourseService() {
        this.courseDAO = new CourseDAO();
        this.studentDAO = new StudentDAO();
        this.enrollmentDAO = new EnrollmentDAO();
    }
    
    // Add new course
    public Long addCourse(Course course) throws SQLException {
        return courseDAO.addCourse(course);
    }
    
    // Add new student
    public Long addStudent(Student student) throws SQLException {
        // Check if email already exists
        Student existingStudent = studentDAO.getStudentByEmail(student.getEmail());
        if (existingStudent != null) {
            throw new RuntimeException("Student with email " + student.getEmail() + " already exists");
        }
        return studentDAO.addStudent(student);
    }
    
    // Enroll student in course
    public Long enrollStudentInCourse(Long courseId, Long studentId) throws SQLException {
        Course course = courseDAO.getCourseById(courseId);
        if (course == null) {
            throw new RuntimeException("Course not found with id: " + courseId);
        }
        
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            throw new RuntimeException("Student not found with id: " + studentId);
        }
        
        // Check if already enrolled
        if (enrollmentDAO.enrollmentExists(course, student)) {
            throw new RuntimeException("Student is already enrolled in this course");
        }
        
        // Check if course is full
        if (course.isFull()) {
            throw new RuntimeException("Course is already full. Capacity: " + course.getCapacity());
        }
        
        // Create enrollment
        Enrollment enrollment = new Enrollment(course, student);
        return enrollmentDAO.addEnrollment(enrollment);
    }
    
    // Get all students enrolled in a specific course
    public List<Student> getStudentsEnrolledInCourse(Long courseId) throws SQLException {
        Course course = courseDAO.getCourseById(courseId);
        if (course == null) {
            throw new RuntimeException("Course not found with id: " + courseId);
        }
        
        List<Enrollment> enrollments = enrollmentDAO.getEnrollmentsByCourse(course);
        return enrollments.stream()
            .map(Enrollment::getStudent)
            .collect(Collectors.toList());
    }
    
    // Get all courses that have reached full capacity
    public List<Course> getFullCapacityCourses() throws SQLException {
        return courseDAO.getFullCapacityCourses();
    }
    
    // Get all courses
    public List<Course> getAllCourses() throws SQLException {
        return courseDAO.getAllCourses();
    }
    
    // Get course by id
    public Course getCourseById(Long id) throws SQLException {
        return courseDAO.getCourseById(id);
    }
    
    // Get all students
    public List<Student> getAllStudents() throws SQLException {
        return studentDAO.getAllStudents();
    }
    
    // Get student by id
    public Student getStudentById(Long id) throws SQLException {
        return studentDAO.getStudentById(id);
    }
}
