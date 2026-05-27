// this file is Spring Boot ↔ Database (Database Manager)
// talks to database

package com.example.todoapp.repository;

import com.example.todoapp.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
//to enable
//save()
//findAll()
//findById()
//deleteById()
//count()

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Integer> {


    // custom fitler
    List<Task> findByCompleted(Boolean completed);

}