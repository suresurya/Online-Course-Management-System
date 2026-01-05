<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Online Course Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .card { margin-bottom: 20px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .badge-full { background-color: #dc3545; }
        .badge-available { background-color: #28a745; }
    </style>
</head>
<body>
    <div class="container mt-4">
        <h1 class="mb-4">🎓 Online Course Management System</h1>
        
        <!-- Success/Error Messages -->
        <c:if test="${not empty sessionScope.successMessage}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                ${sessionScope.successMessage}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
            <c:remove var="successMessage" scope="session"/>
        </c:if>
        <c:if test="${not empty sessionScope.errorMessage}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                ${sessionScope.errorMessage}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
            <c:remove var="errorMessage" scope="session"/>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                ${errorMessage}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <!-- Action Buttons -->
        <div class="row mb-4">
            <div class="col-md-12">
                <a href="<c:url value='/courses/add'/>" class="btn btn-primary">➕ Add New Course</a>
                <a href="<c:url value='/students/add'/>" class="btn btn-success">➕ Add New Student</a>
                <a href="<c:url value='/enrollments/enroll'/>" class="btn btn-info">📝 Enroll Student in Course</a>
                <a href="<c:url value='/enrollments/full-capacity'/>" class="btn btn-warning">⚠️ View Full Capacity Courses</a>
            </div>
        </div>
        
        <!-- Courses Section -->
        <div class="row">
            <div class="col-md-8">
                <div class="card">
                    <div class="card-header bg-primary text-white">
                        <h3>📚 Courses</h3>
                    </div>
                    <div class="card-body">
                        <c:choose>
                            <c:when test="${empty courses}">
                                <div class="alert alert-info">
                                    No courses available. <a href="<c:url value='/courses/add'/>">Add a course</a> to get started.
                                </div>
                            </c:when>
                            <c:otherwise>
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
                                        <c:forEach var="course" items="${courses}">
                                            <tr>
                                                <td>${course.id}</td>
                                                <td>${course.title}</td>
                                                <td>${course.instructor}</td>
                                                <td>${course.capacity}</td>
                                                <td>${course.currentEnrollmentCount}</td>
                                                <td>
                                                    <c:choose>
                                                        <c:when test="${course.full}">
                                                            <span class="badge badge-full">FULL</span>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <span class="badge badge-available">Available</span>
                                                        </c:otherwise>
                                                    </c:choose>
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
                    </div>
                </div>
            </div>
            
            <!-- Students Section -->
            <div class="col-md-4">
                <div class="card">
                    <div class="card-header bg-success text-white">
                        <h3>👥 Students</h3>
                    </div>
                    <div class="card-body">
                        <c:choose>
                            <c:when test="${empty students}">
                                <div class="alert alert-info">
                                    No students registered. <a href="<c:url value='/students/add'/>">Add a student</a>.
                                </div>
                            </c:when>
                            <c:otherwise>
                                <table class="table table-sm">
                                    <thead>
                                        <tr>
                                            <th>ID</th>
                                            <th>Name</th>
                                            <th>Email</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="student" items="${students}">
                                            <tr>
                                                <td>${student.id}</td>
                                                <td>${student.name}</td>
                                                <td>${student.email}</td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
                
                <!-- Full Capacity Alert -->
                <c:if test="${not empty fullCapacityCourses and not empty fullCapacityCourses}">
                    <div class="card mt-3 border-warning">
                        <div class="card-header bg-warning">
                            <h5>⚠️ Full Capacity Courses</h5>
                        </div>
                        <div class="card-body">
                            <p class="text-muted">There are <strong>${fullCapacityCourses.size()}</strong> course(s) at full capacity.</p>
                            <a href="<c:url value='/enrollments/full-capacity'/>" class="btn btn-sm btn-warning">View Details</a>
                        </div>
                    </div>
                </c:if>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

