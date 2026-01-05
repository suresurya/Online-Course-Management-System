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

@WebServlet(name = "CourseServlet", urlPatterns = "/courses/*")
public class CourseServlet extends HttpServlet {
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
        
        if (pathInfo == null || pathInfo.equals("/")) {
            // Show add course form
            request.getRequestDispatcher("/WEB-INF/jsp/add-course.jsp").forward(request, response);
        } else if (pathInfo.equals("/add")) {
            // Show add course form
            request.getRequestDispatcher("/WEB-INF/jsp/add-course.jsp").forward(request, response);
        } else if (pathInfo.startsWith("/")) {
            String[] pathParts = pathInfo.substring(1).split("/");
            if (pathParts.length == 2 && pathParts[1].equals("students")) {
                // View students in course: /courses/{id}/students
                try {
                    Long courseId = Long.parseLong(pathParts[0]);
                    Course course = courseService.getCourseById(courseId);
                    List<Student> students = courseService.getStudentsEnrolledInCourse(courseId);
                    
                    request.setAttribute("course", course);
                    request.setAttribute("students", students);
                    request.getRequestDispatcher("/WEB-INF/jsp/course-students.jsp").forward(request, response);
                } catch (Exception e) {
                    e.printStackTrace();
                    request.setAttribute("errorMessage", "Error: " + e.getMessage());
                    response.sendRedirect(request.getContextPath() + "/home");
                }
            } else {
                request.getRequestDispatcher("/WEB-INF/jsp/add-course.jsp").forward(request, response);
            }
        } else {
            request.getRequestDispatcher("/WEB-INF/jsp/add-course.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if ("add".equals(action)) {
            try {
                Course course = new Course();
                course.setTitle(request.getParameter("title"));
                course.setInstructor(request.getParameter("instructor"));
                course.setDescription(request.getParameter("description"));
                course.setCapacity(Integer.parseInt(request.getParameter("capacity")));
                
                courseService.addCourse(course);
                request.getSession().setAttribute("successMessage", 
                    "Course '" + course.getTitle() + "' added successfully!");
            } catch (Exception e) {
                e.printStackTrace();
                request.getSession().setAttribute("errorMessage", 
                    "Error adding course: " + e.getMessage());
            }
        }
        
        response.sendRedirect(request.getContextPath() + "/home");
    }
}

