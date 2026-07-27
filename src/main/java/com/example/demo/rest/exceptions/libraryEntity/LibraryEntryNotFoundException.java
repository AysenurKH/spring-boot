package com.example.demo.rest.exceptions.libraryEntity;

public class LibraryEntryNotFoundException extends RuntimeException {
    public LibraryEntryNotFoundException(Long id) {
        super("LibraryEntry with the ID "+id+ " not found.");
    }
}
