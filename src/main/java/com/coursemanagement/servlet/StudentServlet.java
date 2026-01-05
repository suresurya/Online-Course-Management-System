package com.coursemanagement.servlet;

import com.coursemanagement.entity.Student;
import com.coursemanagement.service.CourseService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "StudentServlet", urlPatterns = "/students/*")
public class StudentServlet extends HttpServlet {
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
        
        if (pathInfo == null || pathInfo.equals("/") || pathInfo.equals("/add")) {
            // Show add student form
            request.getRequestDispatcher("/WEB-INF/jsp/add-student.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("/WEB-INF/jsp/add-student.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if ("add".equals(action)) {
            try {
                Student student = new Student();
                student.setName(request.getParameter("name"));
                student.setEmail(request.getParameter("email"));
                
                courseService.addStudent(student);
                request.getSession().setAttribute("successMessage", 
                    "Student '" + student.getName() + "' added successfully!");
            } catch (Exception e) {
                e.printStackTrace();
                request.getSession().setAttribute("errorMessage", 
                    "Error adding student: " + e.getMessage());
            }
        }
        
        response.sendRedirect(request.getContextPath() + "/home");
    }
}

