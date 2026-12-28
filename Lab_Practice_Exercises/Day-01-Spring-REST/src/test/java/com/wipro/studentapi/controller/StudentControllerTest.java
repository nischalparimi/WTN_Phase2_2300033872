package com.wipro.studentapi.controller;

import com.wipro.studentapi.model.Student;
import com.wipro.studentapi.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import java.util.Optional;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {
    @Autowired private MockMvc mockMvc;
    @MockitoBean private StudentService studentService;

    @Test
    void listsStudents() throws Exception {
        when(studentService.findAll()).thenReturn(List.of(new Student(1L, "Asha Rao", "Computer Science", "asha@example.com", 88)));
        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].studentId").value(1))
                .andExpect(jsonPath("$[0].studentName").value("Asha Rao"));
    }

    @Test
    void returnsNotFoundForUnknownStudent() throws Exception {
        when(studentService.findById(999L)).thenReturn(Optional.empty());
        mockMvc.perform(get("/students/999")).andExpect(status().isNotFound());
    }

    @Test
    void createsStudentAndValidatesRequest() throws Exception {
        when(studentService.save(any(Student.class))).thenAnswer(invocation -> {
            Student student = invocation.getArgument(0);
            student.setStudentId(3L);
            return student;
        });
        mockMvc.perform(post("/students").contentType(APPLICATION_JSON)
                        .content("{\"studentName\":\"Meera Shah\",\"department\":\"Computer Science\",\"email\":\"meera@example.com\",\"marks\":91}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.studentId").value(3));
        mockMvc.perform(post("/students").contentType(APPLICATION_JSON)
                        .content("{\"studentName\":\"\",\"department\":\"Computer Science\",\"email\":\"bad\",\"marks\":101}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updatesExistingStudent() throws Exception {
        when(studentService.findById(1L)).thenReturn(Optional.of(new Student(1L, "Asha Rao", "Computer Science", "asha@example.com", 88)));
        when(studentService.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));
        mockMvc.perform(put("/students/1").contentType(APPLICATION_JSON)
                        .content("{\"studentName\":\"Asha Updated\",\"department\":\"IT\",\"email\":\"asha@example.com\",\"marks\":90}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentName").value("Asha Updated"));
    }

    @Test
    void deletesExistingStudent() throws Exception {
        when(studentService.deleteById(1L)).thenReturn(true);
        mockMvc.perform(delete("/students/1")).andExpect(status().isNoContent());
        verify(studentService).deleteById(1L);
    }

    @Test
    void allowsTheReactViteDevelopmentOrigin() throws Exception {
        mockMvc.perform(options("/students")
                        .header("Origin", "http://localhost:5173")
                        .header("Access-Control-Request-Method", "POST"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:5173"));
    }
}
