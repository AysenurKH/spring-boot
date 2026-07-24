package com.example.demo.rest.exceptions.libraryEntity;

public class LibraryEntryForUserNotFoundException extends RuntimeException {
    public LibraryEntryForUserNotFoundException(Long userId) {
        super("There are no books in the library of user ID " + userId + ".");
    }
}
