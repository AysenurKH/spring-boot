package com.example.demo.rest.exceptions.libraryEntity;

public class LibraryEntryForBookReviewedNotFoundException extends RuntimeException {
    public LibraryEntryForBookReviewedNotFoundException(Long userId, Long bookId) {
        super("User ID " + userId+ " does not have book ID " +bookId+ " listed in their library to review.");
    }
}
