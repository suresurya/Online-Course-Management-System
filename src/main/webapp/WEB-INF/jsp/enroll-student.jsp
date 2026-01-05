<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Enroll Student in Course</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-4">
        <h2>Enroll Student in Course</h2>
        <hr>
        
        <form action="<c:url value='/enrollments/enroll'/>" method="post">
            <input type="hidden" name="action" value="enroll">
            
            <div class="mb-3">
                <label for="courseId" class="form-label">Select Course *</label>
                <select class="form-select" id="courseId" name="courseId" required>
                    <option value="">-- Select a Course --</option>
                    <c:forEach var="course" items="${courses}">
                        <option value="${course.id}">
                            ${course.title} (Instructor: ${course.instructor}, Available: ${course.availableSlots})
                        </option>
                    </c:forEach>
                </select>
            </div>
            
            <div class="mb-3">
                <label for="studentId" class="form-label">Select Student *</label>
                <select class="form-select" id="studentId" name="studentId" required>
                    <option value="">-- Select a Student --</option>
                    <c:forEach var="student" items="${students}">
                        <option value="${student.id}">
                            ${student.name} (${student.email})
                        </option>
                    </c:forEach>
                </select>
            </div>
            
            <button type="submit" class="btn btn-info">Enroll Student</button>
            <a href="<c:url value='/home'/>" class="btn btn-secondary">Cancel</a>
        </form>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

