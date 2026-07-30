package com.example.demo.rest.exceptions.review;

public class NoReviewsFoundException extends RuntimeException {
    public NoReviewsFoundException() {
        super("There are no reviews.");
    }
}
