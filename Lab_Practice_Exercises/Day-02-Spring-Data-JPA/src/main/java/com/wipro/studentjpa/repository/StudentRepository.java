package com.wipro.studentjpa.repository;

import com.wipro.studentjpa.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByDepartment(String department);
    List<Student> findByStudentName(String studentName);
    List<Student> findByStudentNameContainingIgnoreCase(String namePart);
    List<Student> findByMarksGreaterThan(int marks);
}
