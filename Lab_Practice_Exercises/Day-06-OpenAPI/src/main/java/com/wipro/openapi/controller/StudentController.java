package com.wipro.openapi.controller;

import com.wipro.openapi.model.Student;
import com.wipro.openapi.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
@Tag(name = "Students", description = "Create, find, update, and remove students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) { this.studentService = studentService; }

    @GetMapping
    @Operation(summary = "List students", description = "Returns all students, optionally filtered by exact department name.")
    @ApiResponse(responseCode = "200", description = "Student list returned")
    public List<Student> list(@Parameter(description = "Optional exact department filter", example = "Computer Science")
                              @RequestParam(required = false) String department) {
        return studentService.findAll(department);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a student", description = "Finds one student by its numeric ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Student found", content = @Content(schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "404", description = "No student has this ID")
    })
    public ResponseEntity<Student> get(@Parameter(description = "Student ID", example = "1", required = true)
                                       @PathVariable Long id) {
        return studentService.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create a student", description = "Creates a student and returns its generated ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Student created", content = @Content(schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "400", description = "Request body is invalid")
    })
    public ResponseEntity<Student> create(@io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Student fields. Do not supply studentId when creating.", required = true,
            content = @Content(schema = @Schema(implementation = Student.class))) @Valid @RequestBody Student student) {
        student.setStudentId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.save(student));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a student", description = "Replaces student fields for an existing ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Student updated", content = @Content(schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "404", description = "No student has this ID")
    })
    public ResponseEntity<Student> update(@Parameter(description = "Student ID", example = "1") @PathVariable Long id,
                                          @RequestBody Student student) {
        if (studentService.findById(id).isEmpty()) return ResponseEntity.notFound().build();
        student.setStudentId(id);
        return ResponseEntity.ok(studentService.save(student));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a student", description = "Removes a student by ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Student deleted"),
            @ApiResponse(responseCode = "404", description = "No student has this ID")
    })
    public ResponseEntity<Void> delete(@Parameter(description = "Student ID", example = "1") @PathVariable Long id) {
        return studentService.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
