package com.example.demo.rest.controller;
import java.awt.print.Book;
import java.util.List;
import java.util.Optional;

import com.example.demo.rest.model.BookDTO;
import com.example.demo.service.BookService;
import com.example.demo.service.repository.model.BookEntity;
import org.springframework.http.ResponseEntity;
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
        return bookService.getAllBooks();
    }

    @RequestMapping("/view")
    public String index() {
        return "index.html";
    }

    //GET REQ: BY ID
    @GetMapping("/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) {
        Optional<BookEntity> optionalBook = bookService.getBookById(id);

        if(optionalBook.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        BookEntity bookEntity = optionalBook.get();
        BookDTO bookDTO = new BookDTO(bookEntity.getId(), bookEntity.getAuthor(), bookEntity.getTitle(), bookEntity.getPageNumber());
        return ResponseEntity.ok(bookDTO);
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
