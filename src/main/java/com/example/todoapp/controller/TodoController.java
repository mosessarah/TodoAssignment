package com.example.todoapp.controller;

import com.example.todoapp.exception.ResourceNotFoundException;
import com.example.todoapp.model.Todo;
import com.example.todoapp.service.TodoServiceInterface;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class TodoController {

    TodoServiceInterface todoService;

    public TodoController(TodoServiceInterface todoService) {
        this.todoService = todoService;
    }

    // Add Todo
    @PostMapping("/add")
    public ResponseEntity<Object> addTodo(@Valid @RequestBody Todo todo) {

        return new ResponseEntity<>(todoService.save(todo), HttpStatus.CREATED);

    }

    // Get All Todos
    @GetMapping("/all")
    public ResponseEntity<Object> allTodos() {

        return new ResponseEntity<>(todoService.findAll(), HttpStatus.OK);

    }

    // Get Todo By Id
    @GetMapping("/{id}")
    public ResponseEntity<Object> getTodoById(@PathVariable("id") Integer id) throws ResourceNotFoundException{

        Todo todo = todoService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found."));

        return new ResponseEntity<>(todo, HttpStatus.OK);

    }

    // Update Todo
    @PutMapping("/update/{id}")
    public ResponseEntity<Object> updateTodo(
            @PathVariable("id") Integer id,
            @RequestBody Todo todo)  throws ResourceNotFoundException{

        Todo currentTodo = todoService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found."));

        currentTodo.setTask(todo.getTask());
        currentTodo.setCompleted(todo.getCompleted());

        return new ResponseEntity<>(todoService.save(currentTodo), HttpStatus.OK);

    }

    // Delete Todo
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteTodo(@PathVariable("id") Integer id) throws ResourceNotFoundException{

        Todo currentTodo = todoService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found."));

        todoService.deleteById(id);

        return new ResponseEntity<>(currentTodo, HttpStatus.OK);

    }

    // Get Completed Todos
    @GetMapping("/completed")
    public ResponseEntity<Object> completedTodos() {

        List<Todo> todos = todoService.findByCompleted(true);

        return new ResponseEntity<>(todos, HttpStatus.OK);

    }

    // Get Incomplete Todos
    @GetMapping("/incomplete")
    public ResponseEntity<Object> incompleteTodos() {

        List<Todo> todos = todoService.findByCompleted(false);

        return new ResponseEntity<>(todos, HttpStatus.OK);

    }


}