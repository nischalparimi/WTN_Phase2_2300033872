package com.wipro.studentjpa.service;

import com.wipro.studentjpa.entity.Student;
import com.wipro.studentjpa.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) { this.studentRepository = studentRepository; }
    public Student save(Student student) { return studentRepository.save(student); }
    public List<Student> findAll() { return studentRepository.findAll(); }
    public Optional<Student> findById(Long id) { return studentRepository.findById(id); }
    public boolean deleteById(Long id) {
        if (!studentRepository.existsById(id)) return false;
        studentRepository.deleteById(id);
        return true;
    }
    public List<Student> findByDepartment(String department) { return studentRepository.findByDepartment(department); }
    public List<Student> findByStudentName(String name) { return studentRepository.findByStudentName(name); }
    public List<Student> findByMarksGreaterThan(int marks) { return studentRepository.findByMarksGreaterThan(marks); }
}
