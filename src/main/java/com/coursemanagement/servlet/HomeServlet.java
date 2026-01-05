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

@WebServlet(name = "HomeServlet", urlPatterns = {"/", "/home"})
public class HomeServlet extends HttpServlet {
    private CourseService courseService;
    
    @Override
    public void init() throws ServletException {
        super.init();
        courseService = new CourseService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            List<Course> courses = courseService.getAllCourses();
            List<Student> students = courseService.getAllStudents();
            List<Course> fullCapacityCourses = courseService.getFullCapacityCourses();
            
            request.setAttribute("courses", courses);
            request.setAttribute("students", students);
            request.setAttribute("fullCapacityCourses", fullCapacityCourses);
            
            request.getRequestDispatcher("/WEB-INF/jsp/home.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error loading data: " + e.getMessage());
            try {
                request.getRequestDispatcher("/WEB-INF/jsp/home.jsp").forward(request, response);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}

