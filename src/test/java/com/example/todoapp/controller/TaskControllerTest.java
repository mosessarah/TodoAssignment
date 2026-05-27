package com.example.todoapp.controller;

import com.example.todoapp.model.Task;
import com.example.todoapp.repository.TaskRepository;
import com.example.todoapp.service.TaskService;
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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc(addFilters = false)
public class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskService taskService;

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

    // TEST GET ALL TODOS
    @Test
    @DisplayName("JUNIT test: get all tasks")
    void allTodos() throws Exception {

        // arrange
        taskRepository.saveAll(taskList);

        // act
        ResultActions resultActions =
                mockMvc.perform(get("/task/all"));

        // assert
        resultActions.andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.size()")
                        .value(taskList.size()));

    }

    // TEST GET TODO BY ID
    @Test
    @DisplayName("JUNIT test: get task by id")
    void getTodoById() throws Exception {

        // arrange
        taskRepository.saveAll(taskList);

        Task task = taskRepository.findAll().get(0);

        // act
        ResultActions resultActions =
                mockMvc.perform(get("/task/" + task.getId()));

        // assert
        resultActions.andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.task")
                        .value("Study Spring Boot"));

    }

    // TEST ADD TODO
    @Test
    @DisplayName("JUNIT test: add new task")
    void addTodo() throws Exception {

        // arrange
        String todoJson = """
                {
                    "task": "New Task Task",
                    "completed": false
                }
                """;

        // act
        ResultActions resultActions =
                mockMvc.perform(post("/task/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(todoJson));

        // assert
        resultActions.andExpect(status().isCreated())
                .andDo(print())
                .andExpect(jsonPath("$.task")
                        .value("New Task Task"));

    }

    // TEST UPDATE TODO
    @Test
    @DisplayName("JUNIT test: update task")
    void updateTodo() throws Exception {

        // arrange
        taskRepository.saveAll(taskList);

        Task task = taskRepository.findAll().get(0);

        String updatedTodo = """
                {
                    "task": "Updated Task",
                    "completed": true
                }
                """;

        // act
        ResultActions resultActions =
                mockMvc.perform(put("/task/update/" + task.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatedTodo));

        // assert
        resultActions.andExpect(status().isOk())
                .andDo(print())
                .andExpect(jsonPath("$.task")
                        .value("Updated Task"))
                .andExpect(jsonPath("$.completed")
                        .value(true));

    }

    // TEST DELETE TODO
    @Test
    @DisplayName("JUNIT test: delete task")
    void deleteTodo() throws Exception {

        // arrange
        taskRepository.saveAll(taskList);

        Task task = taskRepository.findAll().get(0);

        // act
        ResultActions resultActions =
                mockMvc.perform(delete("/task/" + task.getId()));

        // assert
        resultActions.andExpect(status().isOk())
                .andDo(print());

    }

}