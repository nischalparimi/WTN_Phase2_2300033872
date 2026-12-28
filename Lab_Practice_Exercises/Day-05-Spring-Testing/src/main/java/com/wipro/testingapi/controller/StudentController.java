package com.wipro.testingapi.controller;

import com.wipro.testingapi.model.Student;
import com.wipro.testingapi.service.StudentNotFoundException;
import com.wipro.testingapi.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) { this.studentService = studentService; }
    @GetMapping public List<Student> all() { return studentService.findAll(); }
    @GetMapping("/{id}") public Student byId(@PathVariable Long id) { return studentService.findById(id); }
    @PostMapping public ResponseEntity<Student> create(@RequestBody Student student) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(student));
    }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.delete(id); return ResponseEntity.noContent().build();
    }
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<Map<String, String>> notFound(StudentNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", exception.getMessage()));
    }
}
