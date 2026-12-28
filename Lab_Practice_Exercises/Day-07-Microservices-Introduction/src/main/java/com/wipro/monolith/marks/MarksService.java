package com.wipro.monolith.marks;

import com.wipro.monolith.student.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MarksService {
    private final ConcurrentHashMap<Long, StudentMarks> marks = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong(1);
    private final StudentService studentService;
    public MarksService(StudentService studentService) { this.studentService = studentService; }
    public List<StudentMarks> findAll() { return marks.values().stream().sorted((a,b) -> a.marksId().compareTo(b.marksId())).toList(); }
    public StudentMarks add(Long studentId, String subject, int score) {
        if (!studentService.exists(studentId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student was not found");
        if (score < 0 || score > 100) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Marks must be between 0 and 100");
        long id = ids.getAndIncrement(); StudentMarks value = new StudentMarks(id, studentId, subject, score);
        marks.put(id, value); return value;
    }
}
