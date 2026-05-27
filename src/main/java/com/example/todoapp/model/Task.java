//define database table and validation rules
//entity class - class that represents the table
package com.example.todoapp.model;

//This imports JPA annotations.
import jakarta.persistence.*;
//Tasks cannot be empty
import jakarta.validation.constraints.NotBlank;
import lombok.*;
//Lombok auto-generates:
//constructors
//getters
//setters

@Entity //@Entity = This class should become a database table. Without this, JPA ignores class.
@NoArgsConstructor //Creates EMPTY constructor automatically.
@AllArgsConstructor //Creates constructor with ALL fields.
@Getter //Automatically creates
@Setter
public class Task {

    //Database table blueprint
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

    @Column(nullable = false)
    @NotBlank(message = "Task cannot be blank.")
    String task;

    Boolean completed;

//    {
//        "task": "sample",
//            "completed": false
//    }

}