# Online Course Management System

A complete Java web application built with **Pure Hibernate ORM**, **JSP/Servlet**, and **Maven** for managing online courses, students, and enrollments.

## 🎯 Framework Selected

**Pure Hibernate ORM 6.4.0** with **JSP/Servlet** web interface (NO Spring Framework).

## 📋 Project Overview

This system provides the following features:
- ✅ Add new courses and students
- ✅ Enroll students in courses (with automatic capacity checking)
- ✅ View students enrolled in a specific course
- ✅ View courses that have reached full capacity
- ✅ Automatic database persistence using MySQL

## 🗂️ Folder Structure

```
online-course-management/
├── pom.xml
├── README.md
├── database/
│   └── schema.sql
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── coursemanagement/
        │           ├── dao/
        │           │   ├── CourseDAO.java
        │           │   ├── StudentDAO.java
        │           │   └── EnrollmentDAO.java
        │           ├── entity/
        │           │   ├── Course.java
        │           │   ├── Student.java
        │           │   └── Enrollment.java
        │           ├── service/
        │           │   └── CourseService.java
        │           ├── servlet/
        │           │   ├── HomeServlet.java
        │           │   ├── CourseServlet.java
        │           │   ├── StudentServlet.java
        │           │   └── EnrollmentServlet.java
        │           └── util/
        │               └── HibernateUtil.java
        ├── resources/
        │   └── hibernate.cfg.xml
        └── webapp/
            ├── index.jsp
            ├── WEB-INF/
            │   ├── web.xml
            │   └── jsp/
            │       ├── home.jsp
            │       ├── add-course.jsp
            │       ├── add-student.jsp
            │       ├── enroll-student.jsp
            │       ├── course-students.jsp
            │       └── full-capacity-courses.jsp
```

## 🚀 Setup Instructions

### Prerequisites
- **JDK 17** or higher
- **Maven 3.6+**
- **MySQL 8.0+**
- **Tomcat 9** or higher
- **IntelliJ IDEA** (recommended) or any Java IDE

### Database Setup

1. **Start MySQL Server** (ensure it's running on `localhost:3306`)

2. **Create Database** (optional - will be auto-created):
   ```sql
   CREATE DATABASE IF NOT EXISTS course_management_db;
   ```

3. **Run SQL Schema** (optional - Hibernate will auto-create tables):
   ```bash
   mysql -u root -proot < database/schema.sql
   ```
   
   Or manually execute the SQL file in MySQL Workbench/Command Line.

### Hibernate Configuration

The database connection is configured in `src/main/resources/hibernate.cfg.xml`:
- **Host:** localhost
- **Port:** 3306
- **Username:** root
- **Password:** root
- **Database:** course_management_db (auto-created)
- **DDL Auto:** update (tables auto-created/updated)

### Building the Project

```bash
mvn clean install
```

This will create a WAR file in the `target` directory: `course-management.war`

### Deploying to Tomcat

#### Option 1: Manual Deployment
1. Copy `target/course-management.war` to Tomcat's `webapps` directory
2. Start Tomcat server
3. Access: http://localhost:8080/course-management/

#### Option 2: Using IntelliJ IDEA
1. Open the project in IntelliJ IDEA
2. Wait for Maven to download dependencies
3. Configure Tomcat 9 server:
   - Run → Edit Configurations
   - Add → Tomcat Server → Local
   - Deployment tab → Add → Artifact → course-management:war
4. Run the server

#### Option 3: Using Maven Tomcat Plugin (for development)
Add to `pom.xml`:
```xml
<plugin>
    <groupId>org.apache.tomcat.maven</groupId>
    <artifactId>tomcat7-maven-plugin</artifactId>
    <version>2.2</version>
    <configuration>
        <port>8080</port>
        <path>/</path>
    </configuration>
</plugin>
```
Then run: `mvn tomcat7:run`

## 📊 Database Schema

### Tables

1. **courses**
   - `id` (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
   - `title` (VARCHAR(255), NOT NULL)
   - `instructor` (VARCHAR(255), NOT NULL)
   - `description` (TEXT)
   - `capacity` (INT, NOT NULL)

2. **students**
   - `id` (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
   - `name` (VARCHAR(255), NOT NULL)
   - `email` (VARCHAR(255), NOT NULL, UNIQUE)
   - `enrollment_date` (DATE, NOT NULL)

3. **enrollments**
   - `id` (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
   - `course_id` (BIGINT, FOREIGN KEY → courses.id)
   - `student_id` (BIGINT, FOREIGN KEY → students.id)
   - `enrollment_date` (DATE, NOT NULL)
   - UNIQUE constraint on (course_id, student_id)

## 🔧 Architecture

### Layers

1. **Entity Layer** (`entity/`)
   - Course, Student, Enrollment entities with JPA annotations
   - Hibernate manages object-relational mapping

2. **DAO Layer** (`dao/`)
   - CourseDAO, StudentDAO, EnrollmentDAO
   - Handles all database operations using Hibernate Session
   - Transaction management

3. **Service Layer** (`service/`)
   - CourseService contains business logic
   - Coordinates between DAOs
   - Handles validation and business rules

4. **Servlet Layer** (`servlet/`)
   - HomeServlet, CourseServlet, StudentServlet, EnrollmentServlet
   - Handles HTTP requests/responses
   - Forwards to JSP views

5. **View Layer** (`webapp/WEB-INF/jsp/`)
   - JSP pages with JSTL for dynamic content
   - Bootstrap 5 for styling

## 🛠️ Technology Stack

- **ORM:** Hibernate 6.4.0 (Pure, no Spring)
- **Web Framework:** JSP/Servlet
- **Build Tool:** Maven
- **Database:** MySQL 8.0
- **Java Version:** JDK 17
- **Server:** Tomcat 9

## ✅ Features

### 1. Add New Course
- Navigate to "Add New Course"
- Fill in: Title, Instructor, Description, Capacity
- Course is automatically saved to MySQL database via Hibernate

### 2. Add New Student
- Navigate to "Add New Student"
- Fill in: Name, Email
- Student is automatically saved to MySQL database via Hibernate

### 3. Enroll Student in Course
- Navigate to "Enroll Student in Course"
- Select a course and student
- System automatically:
  - Checks if course is full
  - Prevents duplicate enrollments
  - Updates enrollment count
  - Saves to database via Hibernate

### 4. View Students in Course
- Click "View Students" on any course
- Shows all enrolled students with details

### 5. View Full Capacity Courses
- Navigate to "View Full Capacity Courses"
- Lists all courses that have reached maximum capacity

## 📝 Key Files

- **hibernate.cfg.xml**: Hibernate configuration (database connection, mappings)
- **HibernateUtil.java**: SessionFactory singleton for Hibernate sessions
- **web.xml**: Servlet mappings and web application configuration
- **DAO Classes**: Database access using Hibernate Session API
- **Service Classes**: Business logic layer
- **Servlets**: Request handling and routing
- **JSP Pages**: View templates with JSTL

## 🔍 Self-Test Checklist

- ✅ All entities properly annotated with JPA
- ✅ Hibernate configuration correct
- ✅ DAO layer uses Hibernate Session correctly
- ✅ Service layer implements business logic
- ✅ Servlets properly mapped in web.xml
- ✅ JSP pages use JSTL correctly
- ✅ No Spring dependencies
- ✅ Maven builds successfully
- ✅ Database auto-creation enabled
- ✅ All CRUD operations work

## 🎓 Features Summary

1. **Pure Hibernate ORM**: No Spring, just Hibernate
2. **DAO Pattern**: Separate data access layer
3. **Service Layer**: Business logic separation
4. **JSP/Servlet**: Standard Java web technology
5. **Maven Build**: Standard project structure
6. **Database Persistence**: Automatic MySQL integration
7. **Capacity Management**: Smart enrollment with capacity checking
8. **Web Interface**: Modern, responsive UI using Bootstrap 5

---

**Built with ❤️ using Pure Hibernate ORM + JSP/Servlet + Maven**
