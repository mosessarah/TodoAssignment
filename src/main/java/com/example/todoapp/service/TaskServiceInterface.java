package com.example.todoapp.service;

import com.example.todoapp.model.Task;

import java.util.List;
import java.util.Optional;

public interface TaskServiceInterface {

    Task save(Task task);

    List<Task> findAll();

    Optional<Task> findById(Integer id);

    void deleteById(Integer id);

    default List<Task> findByCompleted(Boolean completed) {
        return null;
    }
}