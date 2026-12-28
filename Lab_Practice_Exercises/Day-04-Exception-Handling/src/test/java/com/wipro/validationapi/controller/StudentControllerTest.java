package com.wipro.validationapi.controller;

import com.wipro.validationapi.exception.DuplicateStudentException;
import com.wipro.validationapi.exception.InvalidMarksException;
import com.wipro.validationapi.exception.StudentNotFoundException;
import com.wipro.validationapi.model.Student;
import com.wipro.validationapi.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {
    @Autowired private MockMvc mockMvc;
    @MockitoBean private StudentService studentService;

    @Test void createsStudent() throws Exception {
        when(studentService.create(any(Student.class))).thenAnswer(call -> {
            Student student = call.getArgument(0); student.setStudentId(3L); return student;
        });
        mockMvc.perform(post("/students").contentType(APPLICATION_JSON)
                        .content("{\"studentName\":\"Meera Shah\",\"department\":\"CS\",\"email\":\"meera@example.com\",\"marks\":91}"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.studentId").value(3));
    }
    @Test void validatesNameAndEmail() throws Exception {
        mockMvc.perform(post("/students").contentType(APPLICATION_JSON)
                        .content("{\"studentName\":\" \",\"department\":\"CS\",\"email\":\"bad\",\"marks\":80}"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").exists());
    }
    @Test void returnsCustomInvalidMarksResponse() throws Exception {
        when(studentService.create(any(Student.class))).thenThrow(new InvalidMarksException(101));
        mockMvc.perform(post("/students").contentType(APPLICATION_JSON)
                        .content("{\"studentName\":\"Meera Shah\",\"department\":\"CS\",\"email\":\"meera@example.com\",\"marks\":101}"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("Marks must be between 0 and 100; received 101"));
    }
    @Test void returnsConflictForDuplicateEmail() throws Exception {
        when(studentService.create(any(Student.class))).thenThrow(new DuplicateStudentException("asha@example.com"));
        mockMvc.perform(post("/students").contentType(APPLICATION_JSON)
                        .content("{\"studentName\":\"Asha Copy\",\"department\":\"CS\",\"email\":\"asha@example.com\",\"marks\":80}"))
                .andExpect(status().isConflict());
    }
    @Test void returnsNotFoundForMissingStudent() throws Exception {
        when(studentService.findById(999L)).thenThrow(new StudentNotFoundException(999L));
        mockMvc.perform(get("/students/999")).andExpect(status().isNotFound());
    }
    @Test void deletesStudent() throws Exception {
        mockMvc.perform(delete("/students/1")).andExpect(status().isNoContent());
    }
}
