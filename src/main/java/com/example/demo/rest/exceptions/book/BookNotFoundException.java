package com.example.demo.rest.exceptions.book;

public class BookNotFoundException extends RuntimeException{

    public BookNotFoundException(Long id){
        super("Book with ID " + id + " was not found.");
    }
}
