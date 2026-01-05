<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Full Capacity Courses</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .badge-full { background-color: #dc3545; }
    </style>
</head>
<body>
    <div class="container mt-4">
        <h2>⚠️ Courses at Full Capacity</h2>
        <hr>
        
        <c:choose>
            <c:when test="${empty fullCapacityCourses}">
                <div class="alert alert-success">
                    <strong>Great!</strong> No courses are at full capacity. All courses have available slots.
                </div>
            </c:when>
            <c:otherwise>
                <p class="text-muted">The following courses have reached their maximum capacity:</p>
                <table class="table table-striped">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Title</th>
                            <th>Instructor</th>
                            <th>Capacity</th>
                            <th>Enrolled</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="course" items="${fullCapacityCourses}">
                            <tr>
                                <td>${course.id}</td>
                                <td>${course.title}</td>
                                <td>${course.instructor}</td>
                                <td>${course.capacity}</td>
                                <td>${course.currentEnrollmentCount}</td>
                                <td>
                                    <span class="badge badge-full">FULL</span>
                                </td>
                                <td>
                                    <a href="<c:url value='/courses/${course.id}/students'/>" 
                                       class="btn btn-sm btn-outline-primary">View Students</a>
                                </td>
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

