
package com.assignment8.studentgrademanagement.controller;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.test.web.servlet.MvcResult;
import com.jayway.jsonpath.JsonPath;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class StudentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testAddStudentEndpoint() throws Exception {

        String studentJson = """
                {
                    "name": "Pranav",
                    "marks": 85
                }
                """;

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(studentJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Pranav"))
                .andExpect(jsonPath("$.marks").value(85))
                .andExpect(jsonPath("$.grade").value("B"));
    }

    @Test
    void testGetAllStudentsEndpoint() throws Exception {

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk());
    }

    @Test
    void testInvalidMarksEndpoint() throws Exception {

        String studentJson = """
                {
                    "name": "Test Student",
                    "marks": 150
                }
                """;

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(studentJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void testGetStudentByIdEndpoint() throws Exception {

        String studentJson = """
            {
                "name": "Pranav",
                "marks": 85
            }
            """;

        MvcResult result = mockMvc.perform(
                        post("/api/students")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(studentJson))
                .andExpect(status().isOk())
                .andReturn();

        Integer studentId = JsonPath.read(
                result.getResponse().getContentAsString(),
                "$.id");

        mockMvc.perform(get("/api/students/" + studentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Pranav"))
                .andExpect(jsonPath("$.marks").value(85))
                .andExpect(jsonPath("$.grade").value("B"));
    }

    @Test
    void testStudentNotFoundException() throws Exception {

        mockMvc.perform(get("/api/students/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error")
                        .value("Student not found with ID: 999"));
    }

}