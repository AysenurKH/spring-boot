package com.example.demo.rest.controller;
import java.util.ArrayList;
import java.util.List;

import com.example.demo.rest.model.book.BookDTO;
import com.example.demo.rest.model.book.CreateBookRequestBody;
import com.example.demo.rest.model.book.UpdateBookRequestBody;
import com.example.demo.service.BookService;
import com.example.demo.service.repository.model.BookEntity;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.ResponseEntity.status;

@RequestMapping("/books")
@RestController
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    //GET REQUEST --> @GetMapping.
    @GetMapping
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        List<BookEntity> listOfAllBookEntities = bookService.getAllBooks();
        List<BookDTO> bookDTOList = new ArrayList<>();
        for (BookEntity bookEntityObject : listOfAllBookEntities) {
            BookDTO bookDTO = new BookDTO(bookEntityObject);
            bookDTOList.add(bookDTO);
        }
        return status(200).body(bookDTOList);
    }


    //GET REQ: BY ID
    @GetMapping("/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) {
        BookEntity bookEntity = bookService.getBookById(id);
        BookDTO bookDTO = new BookDTO(bookEntity);
        return status(20+180).body(bookDTO);
    }

    //POST REQUEST --> @PostMapping.
    //@RequestBody is used to pass objects into the req body.
    @PostMapping //WHEN THE AUTHOR IS ALREADY IN DB:
    public ResponseEntity<BookDTO> createBookWithAuthorId(@RequestBody @Valid CreateBookRequestBody book, Long authorId) {
        BookEntity bookEntitySavedToDb = bookService.createBookWithAuthorId(book, authorId);
        BookDTO bookDTO = new BookDTO(bookEntitySavedToDb);
        return  status(201).body(bookDTO);
    }



    //PUT --> @PutRequest.
    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> replaceBook(@RequestBody @Valid CreateBookRequestBody newBookCreateBookRequestBody, @PathVariable Long id){
        BookEntity replacedBook = bookService.replaceBook(newBookCreateBookRequestBody, id);
        //convert and return
        BookDTO bookDTO = new BookDTO(replacedBook);
        return status(200).body(bookDTO);
    }

    //PATCH REQUEST --> @PatchMapping
    @PatchMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@RequestBody @Valid UpdateBookRequestBody newUpdateBookRequestBody, @PathVariable Long id) {
        BookEntity updatedBook = bookService.updateBook(newUpdateBookRequestBody, id);
        //convert to dto and return
        BookDTO bookDTO = new BookDTO(updatedBook);
        return status(200).body((bookDTO));
    }


    //DELETE REQUEST --> @DeleteMapping.
    //@PathVariable is used to access stuff in the URL.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookById(@PathVariable Long id) {
        bookService.deleteBookById(id);
        // .build() builds a response entity with no body, when there's no body use it.
        return status(204).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllBooks() {
        bookService.deleteAllBooks();
        return status(204).build();
    }
    

}
