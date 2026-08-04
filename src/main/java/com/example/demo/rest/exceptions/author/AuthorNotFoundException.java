package com.example.demo.rest.exceptions.author;

public class AuthorNotFoundException extends RuntimeException {
    public AuthorNotFoundException(Long id) {

        super("Author with ID " +id+ " is not found.");
    }
}
