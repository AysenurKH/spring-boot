package com.example.demo.rest.exceptions.review;

public class UserHasNoReviewsException extends RuntimeException {
    public UserHasNoReviewsException(Long userId) {
        super("No reviews found for user "+ userId+".");
    }
}
