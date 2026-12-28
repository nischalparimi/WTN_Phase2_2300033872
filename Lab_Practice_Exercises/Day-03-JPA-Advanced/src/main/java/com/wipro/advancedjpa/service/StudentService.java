package com.wipro.advancedjpa.service;

import com.wipro.advancedjpa.dto.StudentRegistrationRequest;
import com.wipro.advancedjpa.entity.Address;
import com.wipro.advancedjpa.entity.Course;
import com.wipro.advancedjpa.entity.Department;
import com.wipro.advancedjpa.entity.Student;
import com.wipro.advancedjpa.repository.CourseRepository;
import com.wipro.advancedjpa.repository.DepartmentRepository;
import com.wipro.advancedjpa.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, DepartmentRepository departmentRepository,
                          CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
        this.courseRepository = courseRepository;
    }

    public Page<Student> findStudents(String departmentName, Pageable pageable) {
        return departmentName == null || departmentName.isBlank()
                ? studentRepository.findAll(pageable)
                : studentRepository.findByDepartment_DepartmentName(departmentName, pageable);
    }
    public List<Student> findSorted(Sort sort) { return studentRepository.findAll(sort); }
    public List<Student> findHighScorers(int minimumMarks) { return studentRepository.findAtLeastMarks(minimumMarks); }
    public Optional<Student> findById(Long id) { return studentRepository.findById(id); }

    @Transactional
    public Student register(StudentRegistrationRequest request) {
        Department department = departmentRepository.findByDepartmentName(request.departmentName())
                .orElseGet(() -> departmentRepository.save(new Department(request.departmentName())));
        Student student = new Student(request.studentName(), request.email(), request.marks());
        student.setDepartment(department);
        student.setAddress(new Address(request.street(), request.city(), request.postalCode()));
        if (request.courses() != null) {
            for (String courseName : request.courses()) {
                Course course = courseRepository.findByCourseName(courseName)
                        .orElseGet(() -> courseRepository.save(new Course(courseName)));
                student.addCourse(course);
            }
        }
        return studentRepository.save(student);
    }
}
