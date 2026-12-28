package com.wipro.monolith.department;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    private final DepartmentService service;
    public DepartmentController(DepartmentService service) { this.service = service; }
    @GetMapping public List<Department> all() { return service.findAll(); }
    @PostMapping public Department add(@RequestBody DepartmentRequest request) { return service.add(request.departmentName()); }
    public record DepartmentRequest(String departmentName) { }
}
