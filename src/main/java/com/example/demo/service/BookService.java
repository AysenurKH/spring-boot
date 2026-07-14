package com.example.demo.service;
import com.example.demo.rest.model.BookDTO;
import com.example.demo.service.repository.BookRepository;
import com.example.demo.service.repository.model.BookEntity;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service //Service is for "business logic", it interacts with the repository.
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookEntity addBook(BookEntity book) {
        return bookRepository.save(book);
    }

    public List<BookEntity> getAllBooks() {
        List<BookEntity> listOfAllBookEntities = bookRepository.findAll();
        return listOfAllBookEntities;
    }

    /**
     *
     */

    //Why do we do this as "Optional" class?
    public BookEntity getBookById(Long id) {
        Optional<BookEntity> optionalBook = bookRepository.findById(id);
        /*
         orElseThrow() is a built-in method of the Optional class
         used to retrieve the wrapped value if present,
         or throw an exception if Optional is empty.
         for converting from optional to the object you want.
         */
        BookEntity bookEntity = optionalBook.orElseThrow();
        return bookEntity;
    }

    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }

    public BookEntity updateBook(BookEntity newBookEntity, Long oldBookId) {
        Optional<BookEntity> optionalBookToBeUpdated = bookRepository.findById(oldBookId);
        BookEntity bookEntityToBeUpdated = optionalBookToBeUpdated.orElseThrow();

        // if I don't touch the id field, will it be populated by the old Id
        // therefore trigger an update instead of an insert?:

        //bookEntityToBeUpdated.setId(newBookEntity.getId());
        bookEntityToBeUpdated.setAuthor(newBookEntity.getAuthor());
        bookEntityToBeUpdated.setTitle(newBookEntity.getTitle());
        bookEntityToBeUpdated.setPageNumber(newBookEntity.getPageNumber());

        //from here on, the bookEntityToBeUpdated is the "new" book.

        bookRepository.save(bookEntityToBeUpdated);
        return bookEntityToBeUpdated;
    }


}
