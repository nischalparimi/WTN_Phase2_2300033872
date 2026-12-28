-- Run these queries after the API has started and created the students table.
USE studentdb;
SHOW TABLES;
SELECT student_id, student_name, department, email, marks FROM students ORDER BY student_id;
SELECT student_id, student_name, department, email, marks
FROM students
WHERE department = 'Computer Science';
SELECT student_id, student_name, department, email, marks
FROM students
WHERE marks > 80;
