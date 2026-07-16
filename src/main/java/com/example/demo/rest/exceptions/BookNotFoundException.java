package com.example.demo.rest.exceptions;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class BookNotFoundException extends RuntimeException{

    public BookNotFoundException(Long id){
        super("Book with ID " + id + " was not found.");
    }
}
