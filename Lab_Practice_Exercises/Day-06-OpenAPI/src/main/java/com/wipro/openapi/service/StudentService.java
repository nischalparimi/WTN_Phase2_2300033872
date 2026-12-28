package com.wipro.openapi.service;

import com.wipro.openapi.model.Student;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);
    public StudentService() {
        save(new Student(null, "Asha Rao", "Computer Science", "asha@example.com", 88));
        save(new Student(null, "Rahul Das", "Information Technology", "rahul@example.com", 76));
    }
    public List<Student> findAll(String department) {
        return students.values().stream().filter(student -> department == null || department.isBlank()
                        || student.getDepartment().equalsIgnoreCase(department))
                .sorted((a,b) -> a.getStudentId().compareTo(b.getStudentId())).toList();
    }
    public Optional<Student> findById(Long id) { return Optional.ofNullable(students.get(id)); }
    public Student save(Student student) {
        if (student.getStudentId() == null) student.setStudentId(nextId.getAndIncrement());
        students.put(student.getStudentId(), student); return student;
    }
    public boolean delete(Long id) { return students.remove(id) != null; }
}
