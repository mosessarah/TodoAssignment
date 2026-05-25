package com.example.todoapp.controller;

import com.example.todoapp.model.Todo;
import com.example.todoapp.service.TodoServiceInterface;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TodoController.class)
public class TodoControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    TodoServiceInterface todoService;

    @Autowired
    ObjectMapper objectMapper;

    // TEST GET ALL TODOS
    @Test
    void allTodos() throws Exception {

        Todo todo1 = new Todo(1, "Study Spring Boot", false);
        Todo todo2 = new Todo(2, "Learn Testing", true);

        Mockito.when(todoService.findAll())
                .thenReturn(Arrays.asList(todo1, todo2));

        mockMvc.perform(get("/todo/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].task").value("Study Spring Boot"))
                .andExpect(jsonPath("$[1].task").value("Learn Testing"));

    }

    // TEST ADD TODO
    @Test
    void addTodo() throws Exception {

        Todo todo = new Todo(1, "New Task", false);

        Mockito.when(todoService.save(Mockito.any(Todo.class)))
                .thenReturn(todo);

        mockMvc.perform(post("/todo/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(todo)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.task").value("New Task"));

    }

}