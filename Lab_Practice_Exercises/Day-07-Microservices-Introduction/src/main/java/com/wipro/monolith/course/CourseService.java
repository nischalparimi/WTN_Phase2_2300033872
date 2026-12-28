package com.wipro.monolith.course;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CourseService {
    private final ConcurrentHashMap<Long, Course> courses = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong(1);
    public CourseService() { add("Java", 4); add("MySQL", 3); }
    public Course add(String name, int credits) { long id = ids.getAndIncrement(); Course value = new Course(id, name, credits); courses.put(id, value); return value; }
    public List<Course> findAll() { return courses.values().stream().sorted((a,b) -> a.courseId().compareTo(b.courseId())).toList(); }
    public boolean exists(Long id) { return courses.containsKey(id); }
}
