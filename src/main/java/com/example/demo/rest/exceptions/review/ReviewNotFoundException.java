package com.example.demo.rest.exceptions.review;

public class ReviewNotFoundException extends RuntimeException {
    public ReviewNotFoundException(Long reviewId) {
        super("Review with ID " +reviewId+ " not found.");
    }
}
