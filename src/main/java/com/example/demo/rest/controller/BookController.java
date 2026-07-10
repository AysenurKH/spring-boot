package com.example.demo.rest.controller;
import java.awt.print.Book;
import java.util.List;
import java.util.Optional;

import com.example.demo.service.BookService;
import com.example.demo.service.repository.model.BookEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/books")
@RestController
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    //GET REQUEST --> @GetMapping.
    @GetMapping
    public List<BookEntity> getAllBooks() {
        return  bookService.getAllBooks();
    }

    //GET REQ: BY ID
    @GetMapping("/{id}")
    public Optional<BookEntity> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    //POST REQUEST --> @PostMapping.
    //@RequestBody is used to pass objects into the req body.
    @PostMapping
    public BookEntity addBook(@RequestBody BookEntity book) {
        return bookService.addBook(book);
    }

    /*

    //Put --> @PutRequest.
    @PutMapping
    public BookEntity updateBook(@RequestBody BookEntity book){
        //Optional<BookEntity> existingBook = this.bookService.getBookById(book.getId());
        BookEntity updatedBook = book;
        updatedBook = this.bookService.updateBook(book);
        return updatedBook;
    }
     */


    //DELETE REQUEST --> @DeleteMapping.
    //@PathVariable is used to access stuff in the URL.
    @DeleteMapping("/{id}")
    public void deleteBookById(@PathVariable Long id) {
        bookService.deleteBookById(id);
    }
    

}
