package com.wipro.advancedjpa.controller;

import com.wipro.advancedjpa.dto.StudentRegistrationRequest;
import com.wipro.advancedjpa.entity.Student;
import com.wipro.advancedjpa.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) { this.studentService = studentService; }

    @GetMapping
    public Page<Student> list(@RequestParam(required = false) String department,
                              @RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "5") int size,
                              @RequestParam(defaultValue = "studentName") String sortBy,
                              @RequestParam(defaultValue = "asc") String direction) {
        Sort sort = "desc".equalsIgnoreCase(direction) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return studentService.findStudents(department, pageable);
    }

    @GetMapping("/sorted")
    public List<Student> sorted(@RequestParam(defaultValue = "studentName") String by,
                                @RequestParam(defaultValue = "asc") String direction) {
        Sort sort = "desc".equalsIgnoreCase(direction) ? Sort.by(by).descending() : Sort.by(by).ascending();
        return studentService.findSorted(sort);
    }

    @GetMapping("/high-scorers")
    public List<Student> highScorers(@RequestParam(defaultValue = "80") int minimumMarks) {
        return studentService.findHighScorers(minimumMarks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> get(@PathVariable Long id) {
        return studentService.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Student> register(@Valid @RequestBody StudentRegistrationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.register(request));
    }
}
