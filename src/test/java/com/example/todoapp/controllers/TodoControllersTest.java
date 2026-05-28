package com.example.todoapp.controllers;

import com.example.todoapp.model.Task;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAllTasks() throws Exception {
        mockMvc.perform(get("/api/v1/tasks"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void testCreateTask() throws Exception {
        Task newTask = new Task(null, "Complete NodeJS Bootcamp", false);
        String json = objectMapper.writeValueAsString(newTask);

        mockMvc.perform(post("/api/v1/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk()) // or isCreated() if you set 201
                .andExpect(jsonPath("$.description").value("Complete NodeJS Bootcamp"))
                .andExpect(jsonPath("$.completed").value(false));
    }

    @Test
    void testDeleteTaskNotFound() throws Exception {
        mockMvc.perform(delete("/api/v1/tasks/999"))
                .andExpect(status().isNotFound());
    }
}
