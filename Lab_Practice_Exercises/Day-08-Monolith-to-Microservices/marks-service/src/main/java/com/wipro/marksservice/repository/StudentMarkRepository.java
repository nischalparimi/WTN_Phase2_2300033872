package com.wipro.marksservice.repository;
import com.wipro.marksservice.entity.StudentMark; import org.springframework.data.jpa.repository.JpaRepository;
public interface StudentMarkRepository extends JpaRepository<StudentMark,Long> {}
