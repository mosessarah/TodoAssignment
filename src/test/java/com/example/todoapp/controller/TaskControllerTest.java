package com.example.todoapp.controller;

import com.example.todoapp.model.Task;
import com.example.todoapp.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc(addFilters = false)
public class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TaskRepository taskRepository;

    private List<Task> taskList;

    @BeforeEach
    void setUp() {
        taskRepository.deleteAll();

        taskList = new ArrayList<>();

        Task task1 = new Task(null, "Study Spring Boot", false);
        Task task2 = new Task(null, "Learn Testing", true);

        taskList.add(task1);
        taskList.add(task2);
    }

    @Test
    @DisplayName("JUNIT test: get all tasks")
    void allTodos() throws Exception {
        taskRepository.saveAll(taskList);

        ResultActions resultActions =
                mockMvc.perform(get("/task/all"));

        resultActions.andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.size()").value(taskList.size()));
    }

    @Test
    @DisplayName("JUNIT test: get task by id")
    void getTodoById() throws Exception {
        taskRepository.saveAll(taskList);

        Task task = taskRepository.findAll().get(0);

        ResultActions resultActions =
                mockMvc.perform(get("/task/" + task.getId()));

        resultActions.andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.description").value("Study Spring Boot"));
    }

    @Test
    @DisplayName("JUNIT test: add new task")
    void addTodo() throws Exception {
        String todoJson = """
                {
                    "description": "New Task Task",
                    "completed": false
                }
                """;

        ResultActions resultActions =
                mockMvc.perform(post("/task/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(todoJson));

        resultActions.andExpect(status().isCreated())
                .andDo(print())
                .andExpect(jsonPath("$.description").value("New Task Task"));
    }

    @Test
    @DisplayName("JUNIT test: update task")
    void updateTodo() throws Exception {
        taskRepository.saveAll(taskList);

        Task task = taskRepository.findAll().get(0);

        String updatedTodo = """
                {
                    "description": "Updated Task",
                    "completed": true
                }
                """;

        ResultActions resultActions =
                mockMvc.perform(put("/task/update/" + task.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedTodo));

        resultActions.andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.description").value("Updated Task"))
                .andExpect(jsonPath("$.completed").value(true));
    }

    @Test
    @DisplayName("JUNIT test: delete task")
    void deleteTodo() throws Exception {
        taskRepository.saveAll(taskList);

        Task task = taskRepository.findAll().get(0);

        ResultActions resultActions =
                mockMvc.perform(delete("/task/" + task.getId()));

        resultActions.andExpect(status().isOk())
                .andDo(print());
    }
}