package com.wipro.studentservice;

import com.wipro.studentservice.client.CourseClient;
import com.wipro.studentservice.dto.CourseResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class StudentServiceApiTest {
    @Autowired MockMvc mvc;
    @MockitoBean CourseClient courseClient;

    @Test
    void createsAndListsStudent() throws Exception {
        mvc.perform(post("/students").contentType(APPLICATION_JSON)
                        .content("{\"studentName\":\"Asha Rao\",\"email\":\"asha@example.com\",\"department\":\"CS\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.studentId").value(1));
        mvc.perform(get("/students")).andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("asha@example.com"));
    }

    @Test
    void exposesCourseLookupThroughFeignClient() throws Exception {
        when(courseClient.getCourse(3L)).thenReturn(new CourseResponse(3L, "Cloud Fundamentals", 4));
        mvc.perform(get("/students/course-catalog/3")).andExpect(status().isOk())
                .andExpect(jsonPath("$.courseName").value("Cloud Fundamentals"));
    }
}
