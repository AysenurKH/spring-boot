package com.example.demo.rest.exceptions.author;

public class NoAuthorsInDatabaseException extends RuntimeException {
    public NoAuthorsInDatabaseException() {
        super("There are no authors in the database.");
    }
}
