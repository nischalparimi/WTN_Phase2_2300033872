USE studentdb;

-- Read the current Student rows.
SELECT student_id, student_name, department, email, marks
FROM students
ORDER BY student_id;

-- Count students in each department.
SELECT department, COUNT(*) AS student_count
FROM students
GROUP BY department
ORDER BY department;

-- List higher-scoring students first.
SELECT student_id, student_name, marks
FROM students
WHERE marks > 80
ORDER BY marks DESC, student_id;

-- Look up one student by their unique email.
SELECT student_id, student_name, department, email, marks
FROM students
WHERE email = 'nila.sen@example.com';
