package com.example.demo.rest.controller;
import java.util.List;

import com.example.demo.service.BookService;
import com.example.demo.service.repository.model.BookEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.BookService;

@RestController
public class BookController {

    private BookService bookService;

    //GET REQUEST --> @GetMapping.
    @GetMapping("/books")
    public List<BookEntity> getAllBooks() {
        return  null;
    }

    //POST REQUEST --> @PostMapping.
    //@RequestBody is used to pass objects into the req body.
    @PostMapping("/books")
    public String addBook(@RequestBody BookEntity book) {

        return "Book added.";
    }

    //DELETE REQUEST --> @DeleteMapping.
    //@PathVariable is used to access stuff in the URL.
    @DeleteMapping("/books/{name}")
    public String deleteBook(@PathVariable String name) {
        return "Book deleted.";
    }
    

}
