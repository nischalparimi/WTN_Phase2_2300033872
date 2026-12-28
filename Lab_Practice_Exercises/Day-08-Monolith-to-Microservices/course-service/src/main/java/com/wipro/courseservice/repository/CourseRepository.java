package com.wipro.courseservice.repository;
import com.wipro.courseservice.entity.Course; import org.springframework.data.jpa.repository.JpaRepository;
public interface CourseRepository extends JpaRepository<Course,Long> {}
