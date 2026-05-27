//Service Layer between controller and repository/database. Decides what happens.
//acts as the middleman between: API requests and database operations
//controller asks for database work, Service will talk to the repository/Database

//Your TaskService is the middle layer that:
//
//        separates API from database
//        handles business logic
//        communicates with repository
//        keeps architecture clean and scalable.

//Why not let controller directly call repository?
//Controller should mainly:
//
//        receive HTTP request
//        call service
//        return HTTP response

package com.example.todoapp.service;

import com.example.todoapp.model.Task;
import com.example.todoapp.repository.TaskRepository; //Allows service to access repository/database methods.
import org.springframework.stereotype.Service; //This class is a Service Bean managed by Spring. Without @Service controller cannot inject TaskService properly

import java.util.List;
import java.util.Optional;

@Service
public class TaskService implements TaskServiceInterface { //follows the contract/rules of TaskServiceInterface.

    TaskRepository taskRepository; //Service now has a communication to database layer.

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task save(Task task) {
        return taskRepository.save(task);
    } //Dependency Injection

    @Override
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    @Override
    public Optional<Task> findById(Integer id) {
        return taskRepository.findById(id);
    }
    //WHY Optional<Task> ? Because maybe: todo exists or todo doesn’t exist. Optional safely handles: found and not found instead of crashing with null.

    @Override
    public void deleteById(Integer id) {
        taskRepository.deleteById(id);
    }

    @Override
    public List<Task> findByCompleted(Boolean completed) {
        return taskRepository.findByCompleted(completed);
    }

}