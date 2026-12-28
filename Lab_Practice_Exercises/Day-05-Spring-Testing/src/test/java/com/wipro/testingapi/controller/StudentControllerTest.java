package com.wipro.testingapi.controller;

import com.wipro.testingapi.model.Student;
import com.wipro.testingapi.service.StudentNotFoundException;
import com.wipro.testingapi.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {
    @Autowired private MockMvc mockMvc;
    @MockitoBean private StudentService studentService;

    @Test void getsStudentList() throws Exception {
        when(studentService.findAll()).thenReturn(List.of(new Student(1L, "Asha Rao", "CS", "asha@example.com", 88)));
        mockMvc.perform(get("/students")).andExpect(status().isOk()).andExpect(jsonPath("$[0].studentName").value("Asha Rao"));
    }
    @Test void getsStudentById() throws Exception {
        when(studentService.findById(1L)).thenReturn(new Student(1L, "Asha Rao", "CS", "asha@example.com", 88));
        mockMvc.perform(get("/students/1")).andExpect(status().isOk()).andExpect(jsonPath("$.studentId").value(1));
    }
    @Test void returns404WhenStudentIsMissing() throws Exception {
        when(studentService.findById(999L)).thenThrow(new StudentNotFoundException(999L));
        mockMvc.perform(get("/students/999")).andExpect(status().isNotFound());
    }
    @Test void postsStudent() throws Exception {
        when(studentService.create(any(Student.class))).thenAnswer(call -> {
            Student student = call.getArgument(0); student.setStudentId(3L); return student;
        });
        mockMvc.perform(post("/students").contentType(APPLICATION_JSON)
                        .content("{\"studentName\":\"Meera Shah\",\"department\":\"CS\",\"email\":\"meera@example.com\",\"marks\":91}"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.studentId").value(3));
    }
    @Test void deletesStudent() throws Exception {
        mockMvc.perform(delete("/students/1")).andExpect(status().isNoContent());
        verify(studentService).delete(1L);
    }
}
