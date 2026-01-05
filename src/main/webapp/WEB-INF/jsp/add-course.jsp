<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add New Course</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-4">
        <h2>Add New Course</h2>
        <hr>
        
        <form action="<c:url value='/courses/add'/>" method="post">
            <input type="hidden" name="action" value="add">
            
            <div class="mb-3">
                <label for="title" class="form-label">Course Title *</label>
                <input type="text" class="form-control" id="title" name="title" required>
            </div>
            
            <div class="mb-3">
                <label for="instructor" class="form-label">Instructor *</label>
                <input type="text" class="form-control" id="instructor" name="instructor" required>
            </div>
            
            <div class="mb-3">
                <label for="description" class="form-label">Description</label>
                <textarea class="form-control" id="description" name="description" rows="4"></textarea>
            </div>
            
            <div class="mb-3">
                <label for="capacity" class="form-label">Capacity *</label>
                <input type="number" class="form-control" id="capacity" name="capacity" min="1" required>
            </div>
            
            <button type="submit" class="btn btn-primary">Add Course</button>
            <a href="<c:url value='/home'/>" class="btn btn-secondary">Cancel</a>
        </form>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

