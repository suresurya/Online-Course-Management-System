package com.coursemanagement.servlet;

import com.coursemanagement.entity.Course;
import com.coursemanagement.entity.Student;
import com.coursemanagement.service.CourseService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "EnrollmentServlet", urlPatterns = "/enrollments/*")
public class EnrollmentServlet extends HttpServlet {
    private CourseService courseService;
    
    @Override
    public void init() throws ServletException {
        super.init();
        courseService = new CourseService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/") || pathInfo.equals("/enroll")) {
            // Show enrollment form
            try {
                List<Course> courses = courseService.getAllCourses();
                List<Student> students = courseService.getAllStudents();
                
                request.setAttribute("courses", courses);
                request.setAttribute("students", students);
                request.getRequestDispatcher("/WEB-INF/jsp/enroll-student.jsp").forward(request, response);
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("errorMessage", "Error: " + e.getMessage());
                response.sendRedirect(request.getContextPath() + "/home");
            }
        } else if (pathInfo.equals("/full-capacity")) {
            // View full capacity courses
            try {
                List<Course> fullCourses = courseService.getFullCapacityCourses();
                request.setAttribute("fullCapacityCourses", fullCourses);
                request.getRequestDispatcher("/WEB-INF/jsp/full-capacity-courses.jsp").forward(request, response);
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("errorMessage", "Error: " + e.getMessage());
                response.sendRedirect(request.getContextPath() + "/home");
            }
        } else {
            request.getRequestDispatcher("/WEB-INF/jsp/enroll-student.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if ("enroll".equals(action)) {
            try {
                Long courseId = Long.parseLong(request.getParameter("courseId"));
                Long studentId = Long.parseLong(request.getParameter("studentId"));
                
                courseService.enrollStudentInCourse(courseId, studentId);
                request.getSession().setAttribute("successMessage", 
                    "Student enrolled successfully!");
            } catch (Exception e) {
                e.printStackTrace();
                request.getSession().setAttribute("errorMessage", 
                    "Error enrolling student: " + e.getMessage());
            }
        }
        
        response.sendRedirect(request.getContextPath() + "/home");
    }
}

