package com.wipro.monolith.marks;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/marks")
public class MarksController {
    private final MarksService service;
    public MarksController(MarksService service) { this.service = service; }
    @GetMapping public List<StudentMarks> all() { return service.findAll(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public StudentMarks add(@RequestBody MarksRequest request) { return service.add(request.studentId(), request.subject(), request.marks()); }
    public record MarksRequest(Long studentId, String subject, int marks) { }
}
