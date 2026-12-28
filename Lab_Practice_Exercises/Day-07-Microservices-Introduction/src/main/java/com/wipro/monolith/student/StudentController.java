package com.wipro.monolith.student;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }
    @GetMapping public List<Student> all() { return service.findAll(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Student register(@RequestBody StudentRequest request) {
        return service.register(request.studentName(), request.email(), request.departmentId(), request.courseIds());
    }
    public record StudentRequest(String studentName, String email, Long departmentId, List<Long> courseIds) { }
}
