package com.wipro.validationapi.service;

import com.wipro.validationapi.exception.DuplicateStudentException;
import com.wipro.validationapi.exception.InvalidMarksException;
import com.wipro.validationapi.exception.StudentNotFoundException;
import com.wipro.validationapi.model.Student;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public StudentService() {
        create(new Student(null, "Asha Rao", "Computer Science", "asha@example.com", 88));
        create(new Student(null, "Rahul Das", "Information Technology", "rahul@example.com", 76));
    }
    public List<Student> findAll() { return students.values().stream().sorted((a,b) -> a.getStudentId().compareTo(b.getStudentId())).toList(); }
    public Student findById(Long id) {
        Student student = students.get(id);
        if (student == null) throw new StudentNotFoundException(id);
        return student;
    }
    public Student create(Student student) {
        validateMarks(student.getMarks());
        if (students.values().stream().anyMatch(existing -> existing.getEmail().equalsIgnoreCase(student.getEmail()))) {
            throw new DuplicateStudentException(student.getEmail());
        }
        student.setStudentId(nextId.getAndIncrement());
        students.put(student.getStudentId(), student);
        return student;
    }
    public Student update(Long id, Student student) {
        validateMarks(student.getMarks());
        Student existing = findById(id);
        boolean duplicate = students.values().stream().anyMatch(other -> !other.getStudentId().equals(id)
                && other.getEmail().equalsIgnoreCase(student.getEmail()));
        if (duplicate) throw new DuplicateStudentException(student.getEmail());
        student.setStudentId(existing.getStudentId());
        students.put(id, student);
        return student;
    }
    public void delete(Long id) {
        if (students.remove(id) == null) throw new StudentNotFoundException(id);
    }
    private void validateMarks(int marks) {
        if (marks < 0 || marks > 100) throw new InvalidMarksException(marks);
    }
}
