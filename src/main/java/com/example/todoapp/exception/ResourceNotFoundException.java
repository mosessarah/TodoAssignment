package com.example.todoapp.exception;

public class ResourceNotFoundException extends Exception {

    public ResourceNotFoundException(String message) {
        super(String.format("%s Please try again.", message));
    }

}