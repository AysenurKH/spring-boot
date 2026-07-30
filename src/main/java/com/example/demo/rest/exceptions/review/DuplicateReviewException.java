package com.example.demo.rest.exceptions.review;

public class DuplicateReviewException extends RuntimeException {
    public DuplicateReviewException(Long bookId, Long userId) {

        super("User with ID " +userId+ " has a review for book ID " +bookId+ " already.");
    }
}
