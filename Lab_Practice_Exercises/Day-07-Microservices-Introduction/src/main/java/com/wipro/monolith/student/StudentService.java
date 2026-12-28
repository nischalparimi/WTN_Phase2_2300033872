package com.wipro.monolith.student;

import com.wipro.monolith.course.CourseService;
import com.wipro.monolith.department.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong(1);
    private final DepartmentService departmentService;
    private final CourseService courseService;
    public StudentService(DepartmentService departmentService, CourseService courseService) {
        this.departmentService = departmentService; this.courseService = courseService;
    }
    public List<Student> findAll() { return students.values().stream().sorted((a,b) -> a.studentId().compareTo(b.studentId())).toList(); }
    public Student register(String name, String email, Long departmentId, List<Long> courseIds) {
        if (!departmentService.exists(departmentId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Department was not found");
        if (courseIds != null && courseIds.stream().anyMatch(id -> !courseService.exists(id))) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "One or more courses were not found");
        }
        long id = ids.getAndIncrement();
        Student student = new Student(id, name, email, departmentId, courseIds == null ? List.of() : List.copyOf(courseIds));
        students.put(id, student); return student;
    }
    public boolean exists(Long id) { return students.containsKey(id); }
}
