package com.example.demo.rest.exceptions.libraryEntity;

public class UserAlreadyHasBookInLibraryException extends RuntimeException {
    public UserAlreadyHasBookInLibraryException(Long userId, Long bookId) {
        super("User with ID " +userId+ " already has the book with ID " +bookId+ " in their library.");
    }
}
