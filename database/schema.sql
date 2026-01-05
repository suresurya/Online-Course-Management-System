-- Online Course Management System Database Schema
-- Database: course_management_db

-- Create database (if not exists)
CREATE DATABASE IF NOT EXISTS course_management_db;
USE course_management_db;

-- Drop tables if they exist (for clean setup)
DROP TABLE IF EXISTS enrollments;
DROP TABLE IF EXISTS courses;
DROP TABLE IF EXISTS students;

-- Create courses table
CREATE TABLE courses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    instructor VARCHAR(255) NOT NULL,
    description TEXT,
    capacity INT NOT NULL CHECK (capacity > 0),
    INDEX idx_title (title),
    INDEX idx_instructor (instructor)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create students table
CREATE TABLE students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    enrollment_date DATE NOT NULL,
    INDEX idx_email (email),
    INDEX idx_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create enrollments table
CREATE TABLE enrollments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_id BIGINT NOT NULL,
    student_id BIGINT NOT NULL,
    enrollment_date DATE NOT NULL,
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    UNIQUE KEY unique_enrollment (course_id, student_id),
    INDEX idx_course (course_id),
    INDEX idx_student (student_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insert sample courses
INSERT INTO courses (title, instructor, description, capacity) VALUES
('Introduction to Java Programming', 'Dr. John Smith', 'Learn the fundamentals of Java programming language including OOP concepts, data structures, and algorithms.', 30),
('Web Development with Spring Boot', 'Prof. Sarah Johnson', 'Master Spring Boot framework for building robust web applications and RESTful APIs.', 25),
('Database Management Systems', 'Dr. Michael Brown', 'Comprehensive course on database design, SQL, and database administration.', 35),
('Advanced Hibernate', 'Prof. Emily Davis', 'Deep dive into Hibernate ORM, mapping strategies, and performance optimization.', 20),
('Software Engineering Principles', 'Dr. Robert Wilson', 'Learn software development lifecycle, design patterns, and best practices.', 40);

-- Insert sample students
INSERT INTO students (name, email, enrollment_date) VALUES
('Alice Johnson', 'alice.johnson@email.com', '2024-01-15'),
('Bob Williams', 'bob.williams@email.com', '2024-01-20'),
('Charlie Brown', 'charlie.brown@email.com', '2024-02-01'),
('Diana Prince', 'diana.prince@email.com', '2024-02-05'),
('Edward Norton', 'edward.norton@email.com', '2024-02-10'),
('Fiona Apple', 'fiona.apple@email.com', '2024-02-15'),
('George Lucas', 'george.lucas@email.com', '2024-02-20'),
('Hannah Montana', 'hannah.montana@email.com', '2024-03-01');

-- Insert sample enrollments
INSERT INTO enrollments (course_id, student_id, enrollment_date) VALUES
(1, 1, '2024-01-16'),
(1, 2, '2024-01-21'),
(1, 3, '2024-02-02'),
(2, 1, '2024-01-17'),
(2, 4, '2024-02-06'),
(2, 5, '2024-02-11'),
(3, 2, '2024-01-22'),
(3, 3, '2024-02-03'),
(3, 6, '2024-02-16'),
(4, 4, '2024-02-07'),
(4, 5, '2024-02-12'),
(4, 7, '2024-02-21'),
(5, 6, '2024-02-17'),
(5, 7, '2024-02-22'),
(5, 8, '2024-03-02');

-- Verify data
SELECT 'Courses:' AS '';
SELECT * FROM courses;

SELECT 'Students:' AS '';
SELECT * FROM students;

SELECT 'Enrollments:' AS '';
SELECT e.id, c.title AS course, s.name AS student, e.enrollment_date 
FROM enrollments e
JOIN courses c ON e.course_id = c.id
JOIN students s ON e.student_id = s.id;

-- Query: Courses at full capacity
SELECT 'Courses at Full Capacity:' AS '';
SELECT c.id, c.title, c.capacity, COUNT(e.id) AS enrolled
FROM courses c
LEFT JOIN enrollments e ON c.id = e.course_id
GROUP BY c.id, c.title, c.capacity
HAVING COUNT(e.id) >= c.capacity;

