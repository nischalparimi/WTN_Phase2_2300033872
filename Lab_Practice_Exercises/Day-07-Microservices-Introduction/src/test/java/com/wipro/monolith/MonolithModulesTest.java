package com.wipro.monolith;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
class MonolithModulesTest {
    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    @Test void exposesAllFourModules() throws Exception {
        mockMvc.perform(get("/departments")).andExpect(status().isOk()).andExpect(jsonPath("$[0].departmentName").value("Computer Science"));
        mockMvc.perform(get("/courses")).andExpect(status().isOk()).andExpect(jsonPath("$[0].courseName").value("Java"));
        mockMvc.perform(get("/students")).andExpect(status().isOk());
        mockMvc.perform(get("/marks")).andExpect(status().isOk());
    }

    @Test void registersStudentThenAddsMarksThroughDependentModule() throws Exception {
        String body = "{\"studentName\":\"Meera Shah\",\"email\":\"meera@example.com\",\"departmentId\":1,\"courseIds\":[1,2]}";
        String studentJson = mockMvc.perform(post("/students").contentType(APPLICATION_JSON).content(body))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        JsonNode student = objectMapper.readTree(studentJson);
        String marksBody = "{\"studentId\":" + student.get("studentId").asLong() + ",\"subject\":\"Java\",\"marks\":91}";
        mockMvc.perform(post("/marks").contentType(APPLICATION_JSON).content(marksBody))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.marks").value(91));
    }

    @Test void rejectsStudentWithUnknownDepartment() throws Exception {
        mockMvc.perform(post("/students").contentType(APPLICATION_JSON)
                        .content("{\"studentName\":\"Meera Shah\",\"email\":\"meera@example.com\",\"departmentId\":999,\"courseIds\":[]}"))
                .andExpect(status().isNotFound());
    }
}
