//Any Service class using this interface MUST provide these methods

package com.example.todoapp.service;

import com.example.todoapp.model.Task;

import java.util.List;
import java.util.Optional;


// required method signatures
///Every TaskService MUST have:
//- save()
//- findAll()
//- findById()
//- deleteById()
//- findByCompleted()

public interface TaskServiceInterface {

    //derived from the FEATURES/endpoints your app needs.

    Task save(Task task);

    List<Task> findAll();

    Optional<Task> findById(Integer id);

    void deleteById(Integer id);

    List<Task> findByCompleted(Boolean completed);

}