package com.wipro.monolith.department;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DepartmentService {
    private final ConcurrentHashMap<Long, Department> departments = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong(1);
    public DepartmentService() { add("Computer Science"); add("Information Technology"); }
    public Department add(String name) { long id = ids.getAndIncrement(); Department value = new Department(id, name); departments.put(id, value); return value; }
    public List<Department> findAll() { return departments.values().stream().sorted((a,b) -> a.departmentId().compareTo(b.departmentId())).toList(); }
    public boolean exists(Long id) { return departments.containsKey(id); }
}
