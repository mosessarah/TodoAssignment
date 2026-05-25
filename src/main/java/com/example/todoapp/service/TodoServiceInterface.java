package com.example.todoapp.service;

import com.example.todoapp.model.Todo;

import java.util.List;
import java.util.Optional;

public interface TodoServiceInterface {

    Todo save(Todo todo);

    List<Todo> findAll();

    Optional<Todo> findById(Integer id);

    void deleteById(Integer id);

    List<Todo> findByCompleted(Boolean completed);

}