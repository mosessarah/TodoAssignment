package com.example.todoapp.controllers;

import com.example.todoapp.exception.ResourceNotFoundException;
import com.example.todoapp.model.Task;
import com.example.todoapp.service.TaskServiceInterface;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskServiceInterface todoService;

    public TaskController(TaskServiceInterface todoService) {
        this.todoService = todoService;
    }

    // Add Task
    @PostMapping("/add")
    public ResponseEntity<Object> addTodo(@Valid @RequestBody Task task) {

        return new ResponseEntity<>(todoService.save(task), HttpStatus.CREATED);
    }

    // Get All Tasks
    @GetMapping("/all")
    public ResponseEntity<Object> allTodos() {

        return new ResponseEntity<>(todoService.findAll(), HttpStatus.OK);
    }

    // Get Task By Id
    @GetMapping("/{id}")
    public ResponseEntity<Object> getTodoById(@PathVariable Integer id) {

        Task task = todoService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found."));

        return new ResponseEntity<>(task, HttpStatus.OK);
    }

    // Update Task
    @PutMapping("/update/{id}")
    public ResponseEntity<Object> updateTodo(
            @PathVariable Integer id,
            @Valid @RequestBody Task task) {

        Task currentTask = todoService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found."));

        currentTask.setDescription(task.getDescription());
        currentTask.setCompleted(task.getCompleted());

        return new ResponseEntity<>(todoService.save(currentTask), HttpStatus.OK);
    }

    // Delete Task
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteTodo(@PathVariable Integer id) {

        Task currentTask = todoService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found."));

        todoService.deleteById(id);

        return new ResponseEntity<>(currentTask, HttpStatus.OK);
    }

    // Get Completed Tasks
    @GetMapping("/completed")
    public ResponseEntity<Object> completedTodos() {

        List<Task> tasks = todoService.findByCompleted(true);

        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }

    // Get Incomplete Tasks
    @GetMapping("/incomplete")
    public ResponseEntity<Object> incompleteTodos() {

        List<Task> tasks = todoService.findByCompleted(false);

        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }
}