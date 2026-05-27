//Controller layer - Handling HTTP requests and responses.

//receives requests from:
//
//        Postman
//        frontend apps
//        browsers
//
//        and decides:
//
//        what service method to call
//        what response to return

package com.example.todoapp.controller;

import com.example.todoapp.exception.ResourceNotFoundException;
import com.example.todoapp.model.Task;
import com.example.todoapp.service.TaskServiceInterface;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    TaskServiceInterface todoService;

    public TaskController(TaskServiceInterface todoService) {
        this.todoService = todoService;
    }

    // Add Task
    @PostMapping("/add")
    public ResponseEntity<Object> addTodo(@Valid @RequestBody Task task) {

        return new ResponseEntity<>(todoService.save(task), HttpStatus.CREATED);

    }

    // Get All Todos
    @GetMapping("/all")
    public ResponseEntity<Object> allTodos() {

        return new ResponseEntity<>(todoService.findAll(), HttpStatus.OK);

    }

    // Get Task By Id
    @GetMapping("/{id}")
    public ResponseEntity<Object> getTodoById(@PathVariable("id") Integer id) throws ResourceNotFoundException{

        Task task = todoService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found."));

        return new ResponseEntity<>(task, HttpStatus.OK);

    }

    // Update Task
    @PutMapping("/update/{id}")
    public ResponseEntity<Object> updateTodo(
            @PathVariable("id") Integer id,
            @RequestBody Task task)  throws ResourceNotFoundException{

        Task currentTask = todoService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found."));

        currentTask.setTask(task.getTask());
        currentTask.setCompleted(task.getCompleted());

        return new ResponseEntity<>(todoService.save(currentTask), HttpStatus.OK);

    }

    // Delete Task
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteTodo(@PathVariable("id") Integer id) throws ResourceNotFoundException{

        Task currentTask = todoService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found."));

        todoService.deleteById(id);

        return new ResponseEntity<>(currentTask, HttpStatus.OK);

    }

    // Get Completed Todos
    @GetMapping("/completed")
    public ResponseEntity<Object> completedTodos() {

        List<Task> tasks = todoService.findByCompleted(true);

        return new ResponseEntity<>(tasks, HttpStatus.OK);

    }

    // Get Incomplete Todos
    @GetMapping("/incomplete")
    public ResponseEntity<Object> incompleteTodos() {

        List<Task> tasks = todoService.findByCompleted(false);

        return new ResponseEntity<>(tasks, HttpStatus.OK);

    }


}