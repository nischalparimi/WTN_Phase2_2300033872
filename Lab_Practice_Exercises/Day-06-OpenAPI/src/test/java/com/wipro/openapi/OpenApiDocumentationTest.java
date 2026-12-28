package com.wipro.openapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class OpenApiDocumentationTest {
    @Autowired private MockMvc mockMvc;

    @Test void publishesOpenApiDocumentWithCrudOperations() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Student Management API"))
                .andExpect(jsonPath("$.paths['/students'].get").exists())
                .andExpect(jsonPath("$.paths['/students'].post").exists())
                .andExpect(jsonPath("$.paths['/students/{id}'].put").exists())
                .andExpect(jsonPath("$.paths['/students/{id}'].delete").exists());
    }
    @Test void servesSwaggerUi() throws Exception {
        mockMvc.perform(get("/swagger-ui/index.html")).andExpect(status().isOk());
    }
    @Test void getsStudentAndDepartmentParameterWorks() throws Exception {
        mockMvc.perform(get("/students/1")).andExpect(status().isOk()).andExpect(jsonPath("$.studentName").value("Asha Rao"));
        mockMvc.perform(get("/students").param("department", "Computer Science"))
                .andExpect(status().isOk()).andExpect(jsonPath("$[0].department").value("Computer Science"));
    }
    @Test void createsUpdatesAndDeletesStudent() throws Exception {
        String body = "{\"studentName\":\"Meera Shah\",\"department\":\"Computer Science\",\"email\":\"meera@example.com\",\"marks\":91}";
        mockMvc.perform(post("/students").contentType(APPLICATION_JSON).content(body)).andExpect(status().isCreated());
        mockMvc.perform(put("/students/1").contentType(APPLICATION_JSON)
                        .content("{\"studentName\":\"Asha Updated\",\"department\":\"IT\",\"email\":\"asha@example.com\",\"marks\":90}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.studentName").value("Asha Updated"));
        mockMvc.perform(delete("/students/2")).andExpect(status().isNoContent());
    }
}
