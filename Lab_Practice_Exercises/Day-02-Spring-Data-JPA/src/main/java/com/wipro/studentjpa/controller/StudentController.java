package com.wipro.studentjpa.controller;

import com.wipro.studentjpa.entity.Student;
import com.wipro.studentjpa.service.StudentService;
import jakarta.validation.Valid;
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
    public List<Student> list(@RequestParam(required = false) String department,
                              @RequestParam(required = false) String name,
                              @RequestParam(required = false) Integer marksGreaterThan) {
        if (department != null) return studentService.findByDepartment(department);
        if (name != null) return studentService.findByStudentName(name);
        if (marksGreaterThan != null) return studentService.findByMarksGreaterThan(marksGreaterThan);
        return studentService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> get(@PathVariable Long id) {
        return studentService.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Student> create(@Valid @RequestBody Student student) {
        student.setStudentId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.save(student));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return studentService.deleteById(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
