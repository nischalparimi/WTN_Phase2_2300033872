package com.wipro.studentservice.controller;
import com.wipro.studentservice.entity.Student;
import com.wipro.studentservice.service.StudentService;
import com.wipro.studentservice.client.CourseClient;
import com.wipro.studentservice.dto.CourseResponse;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/students") public class StudentController {
 private final StudentService service; private final CourseClient courseClient; public StudentController(StudentService service, CourseClient courseClient){this.service=service;this.courseClient=courseClient;}
 @GetMapping public List<Student> all(){return service.findAll();}
 @GetMapping("/course-catalog/{courseId}") public CourseResponse course(@PathVariable Long courseId){return courseClient.getCourse(courseId);}
 @GetMapping("/{id}") public ResponseEntity<Student> byId(@PathVariable Long id){return service.findById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
 @PostMapping public ResponseEntity<Student> create(@RequestBody Student student){student.setStudentId(null);return ResponseEntity.status(HttpStatus.CREATED).body(service.save(student));}
 @PutMapping("/{id}") public ResponseEntity<Student> update(@PathVariable Long id,@RequestBody Student student){if(service.findById(id).isEmpty())return ResponseEntity.notFound().build();student.setStudentId(id);return ResponseEntity.ok(service.save(student));}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){return service.delete(id)?ResponseEntity.noContent().build():ResponseEntity.notFound().build();}
}
