-- Run after starting the application and creating students with POST /students.
USE studentadvanced;
SELECT s.student_id, s.student_name, s.department_id, s.address_id, s.marks,
       d.department_name, a.city
FROM students s
JOIN department d ON d.department_id = s.department_id
JOIN address a ON a.address_id = s.address_id
ORDER BY s.student_id;
SELECT s.student_name, c.course_name
FROM students s
JOIN student_courses sc ON sc.student_id = s.student_id
JOIN course c ON c.course_id = sc.course_id
ORDER BY s.student_name, c.course_name;
