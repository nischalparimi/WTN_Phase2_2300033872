package com.wipro.testingapi.service;

import com.wipro.testingapi.model.Student;
import com.wipro.testingapi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) { this.studentRepository = studentRepository; }
    public List<Student> findAll() { return studentRepository.findAll(); }
    public Student findById(Long id) { return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id)); }
    public Student create(Student student) { student.setStudentId(null); return studentRepository.save(student); }
    public void delete(Long id) {
        if (!studentRepository.existsById(id)) throw new StudentNotFoundException(id);
        studentRepository.deleteById(id);
    }
}
