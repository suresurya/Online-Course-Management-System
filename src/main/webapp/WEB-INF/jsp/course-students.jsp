<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Course Students</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-4">
        <h2>Students Enrolled in Course</h2>
        <hr>
        
        <c:if test="${not empty course}">
            <div class="card mb-4">
                <div class="card-header bg-primary text-white">
                    <h4>${course.title}</h4>
                </div>
                <div class="card-body">
                    <p><strong>Instructor:</strong> ${course.instructor}</p>
                    <p><strong>Description:</strong> ${course.description}</p>
                    <p><strong>Capacity:</strong> ${course.capacity}</p>
                    <p><strong>Enrolled:</strong> ${course.currentEnrollmentCount}</p>
                    <p><strong>Available Slots:</strong> ${course.availableSlots}</p>
                </div>
            </div>
        </c:if>
        
        <h3>Enrolled Students</h3>
        <c:choose>
            <c:when test="${empty students}">
                <div class="alert alert-info">
                    No students enrolled in this course yet.
                </div>
            </c:when>
            <c:otherwise>
                <table class="table table-striped">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Enrollment Date</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="student" items="${students}">
                            <tr>
                                <td>${student.id}</td>
                                <td>${student.name}</td>
                                <td>${student.email}</td>
                                <td>${student.enrollmentDate}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
        
        <a href="<c:url value='/home'/>" class="btn btn-secondary">Back to Home</a>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

