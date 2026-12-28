package com.wipro.monolith.course;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService service;
    public CourseController(CourseService service) { this.service = service; }
    @GetMapping public List<Course> all() { return service.findAll(); }
    @PostMapping public Course add(@RequestBody CourseRequest request) { return service.add(request.courseName(), request.credits()); }
    public record CourseRequest(String courseName, int credits) { }
}
