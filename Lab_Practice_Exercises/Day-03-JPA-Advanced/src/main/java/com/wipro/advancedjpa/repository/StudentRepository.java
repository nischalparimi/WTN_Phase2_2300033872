package com.wipro.advancedjpa.repository;

import com.wipro.advancedjpa.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Page<Student> findByDepartment_DepartmentName(String departmentName, Pageable pageable);

    @Query("select s from Student s where s.marks >= :minimumMarks")
    List<Student> findAtLeastMarks(@Param("minimumMarks") int minimumMarks);
}
