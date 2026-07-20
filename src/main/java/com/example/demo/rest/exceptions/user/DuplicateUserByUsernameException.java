package com.example.demo.rest.exceptions.user;

public class DuplicateUserByUsernameException extends RuntimeException {
    public DuplicateUserByUsernameException(String username) {
        super("User \"" + username + "\" already exists");
    }
}
