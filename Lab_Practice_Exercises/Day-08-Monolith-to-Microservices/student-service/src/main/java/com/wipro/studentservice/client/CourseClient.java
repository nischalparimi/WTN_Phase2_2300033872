package com.wipro.studentservice.client;

import com.wipro.studentservice.dto.CourseResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "course-service")
public interface CourseClient {
    @GetMapping("/courses/{courseId}")
    CourseResponse getCourse(@PathVariable("courseId") Long courseId);
}
