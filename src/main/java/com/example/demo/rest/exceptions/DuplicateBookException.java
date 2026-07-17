package com.example.demo.rest.exceptions;

public class DuplicateBookException extends RuntimeException {
    public DuplicateBookException() {
        super("This book already exists.");
    }
}
