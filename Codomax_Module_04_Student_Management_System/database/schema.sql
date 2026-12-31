CREATE DATABASE IF NOT EXISTS codomax_student_db;
USE codomax_student_db;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    department VARCHAR(50) NOT NULL,
    marks DECIMAL(5,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_student_marks CHECK (marks >= 0 AND marks <= 100)
);

-- Optional sample records
INSERT INTO students (name, email, department, marks)
VALUES
('Arun Kumar', 'arun@example.com', 'CSE', 85.00),
('Priya', 'priya@example.com', 'IT', 91.50)
ON DUPLICATE KEY UPDATE name = VALUES(name);
