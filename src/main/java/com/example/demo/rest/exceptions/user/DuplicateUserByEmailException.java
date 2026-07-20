package com.example.demo.rest.exceptions.user;

public class DuplicateUserByEmailException extends RuntimeException {
    public DuplicateUserByEmailException(String email) {
        super("User with email \"" + email + "\" already exists.");
    }
}
