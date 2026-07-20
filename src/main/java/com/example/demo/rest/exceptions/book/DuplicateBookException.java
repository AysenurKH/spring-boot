package com.example.demo.rest.exceptions.book;

public class DuplicateBookException extends RuntimeException {
    public DuplicateBookException() {
        super("This book already exists.");
    }
}
