package com.wipro.testingapi.repository;

import com.wipro.testingapi.model.Student;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryStudentRepository implements StudentRepository {
    private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);
    public InMemoryStudentRepository() {
        save(new Student(null, "Asha Rao", "Computer Science", "asha@example.com", 88));
        save(new Student(null, "Rahul Das", "Information Technology", "rahul@example.com", 76));
    }
    public List<Student> findAll() { return students.values().stream().sorted((a,b) -> a.getStudentId().compareTo(b.getStudentId())).toList(); }
    public Optional<Student> findById(Long id) { return Optional.ofNullable(students.get(id)); }
    public Student save(Student student) {
        if (student.getStudentId() == null) student.setStudentId(nextId.getAndIncrement());
        students.put(student.getStudentId(), student); return student;
    }
    public void deleteById(Long id) { students.remove(id); }
    public boolean existsById(Long id) { return students.containsKey(id); }
}
