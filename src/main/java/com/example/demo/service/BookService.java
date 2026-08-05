package com.example.demo.service;
import com.example.demo.rest.exceptions.AllFieldsOfRequestBodyEmptyException;
import com.example.demo.rest.exceptions.book.BookNotFoundException;
import com.example.demo.rest.exceptions.book.DuplicateBookException;
import com.example.demo.rest.model.book.CreateBookRequestBody;
import com.example.demo.rest.model.book.UpdateBookRequestBody;
import com.example.demo.service.repository.BookRepository;
import com.example.demo.service.repository.model.AuthorEntity;
import com.example.demo.service.repository.model.BookEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service //Service is for "business logic", it interacts with the repository.
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;

    public BookService(BookRepository bookRepository, AuthorService authorService) {
        this.bookRepository = bookRepository;
        this.authorService= authorService;
    }

    // AuthorId is in the request body
    public BookEntity createBookWithAuthorId(CreateBookRequestBody book) {
        if (bookRepository.existsByTitle(book.getTitle())) {
            throw new DuplicateBookException();
        }
        // check if author exists in db, if so save the book with that author's id
        // if not: create author in DB, save the book using the new author id

        AuthorEntity author = authorService.getAuthorById(book.getAuthorId());

        BookEntity bookEntityToBeAdded = new BookEntity(book, author);
        return bookRepository.save(bookEntityToBeAdded);
    }

    public List<BookEntity> getAllBooks() {
        List<BookEntity> listOfAllBookEntities = bookRepository.findAll();
        return listOfAllBookEntities;
    }


    public BookEntity getBookById(Long id) {
        Optional<BookEntity> optionalBook = bookRepository.findById(id);
        /*
         orElseThrow() is a built-in method of the Optional class
         used to retrieve the wrapped value if present,
         or throw an exception if Optional is empty.
         for converting from optional to the object you want.
         */
        BookEntity bookEntity = optionalBook.orElseThrow(() -> new BookNotFoundException(id));
        return bookEntity;
    }

    public void deleteBookById(Long id) {
        if (!bookRepository.existsById(id)){
            throw new BookNotFoundException(id);
        }
        bookRepository.deleteById(id);

    }

    public BookEntity replaceBook(CreateBookRequestBody newBookCreateBookRequestBody, Long oldBookId) {
        Optional<BookEntity> optionalBookToBeUpdated = bookRepository.findById(oldBookId);
        BookEntity bookEntityToBeUpdated = optionalBookToBeUpdated.orElseThrow(() -> new BookNotFoundException(oldBookId));

        // if I don't touch the id field, will it be populated by the old Id
        // therefore trigger an update instead of an insert?: ---> YES IT WILL BE!
        //bookEntityToBeUpdated.setId(newBookEntity.getId());

        AuthorEntity authorEntity = authorService.getAuthorById(newBookCreateBookRequestBody.getAuthorId());
        bookEntityToBeUpdated.setAuthor(authorEntity);
        bookEntityToBeUpdated.setTitle(newBookCreateBookRequestBody.getTitle());
        bookEntityToBeUpdated.setPageNumber(newBookCreateBookRequestBody.getPageNumber());
        bookEntityToBeUpdated.setPublicationYear(newBookCreateBookRequestBody.getPublicationYear());

        //from here on, the bookEntityToBeUpdated is the "new" book.

        bookRepository.save(bookEntityToBeUpdated);
        return bookEntityToBeUpdated;
    }

    public BookEntity updateBook(UpdateBookRequestBody newUpdateBookRequestBody, Long id) {
        Optional<BookEntity> optionalBook = bookRepository.findById(id);
        BookEntity existingBookEntity = optionalBook.orElseThrow(() -> new BookNotFoundException(id));

        /**
         * if(newBookEntity.getAuthor().equals(null)) {
         *             existingBookEntity.setAuthor(newBookEntity.getAuthor());
         *         }
         *
         *         Apparently this always evaluates to false because you cannot call
         *         .equals() on a null without it throwing a null pointer exception.
         *         Gotta use " != "
         */

        // If all fields in the req body are omitted then we throw an exception
        if (newUpdateBookRequestBody.getAuthorId() == null &&
                newUpdateBookRequestBody.getTitle() == null &&
                newUpdateBookRequestBody.getPageNumber() == 0 &&
                newUpdateBookRequestBody.getPublicationYear() == 0) {
            throw new AllFieldsOfRequestBodyEmptyException();
        }


        if (newUpdateBookRequestBody.getAuthorId() != null) {
            AuthorEntity authorEntity = authorService.getAuthorById(newUpdateBookRequestBody.getAuthorId());
            existingBookEntity.setAuthor(authorEntity);
        }
        if(newUpdateBookRequestBody.getTitle() != null) {
            existingBookEntity.setTitle(newUpdateBookRequestBody.getTitle());
        }

        /**
         * if(newBookEntity.getPageNumber() != null)
         * This one says the != cannot be applied to int. This is bc int is a primitive value so it can never be null.
         * However in an HTTP request body, if an int field is empty, then it evaluates to int default value of 0.
         * So I should check for 0, not null.
         * - Apparently another option is to change int to Integer, but I feel like I don't need that; since a book
         *   cannot be 0 pages in my case anyway.
         */
        if(newUpdateBookRequestBody.getPageNumber() != 0) {
            existingBookEntity.setPageNumber(newUpdateBookRequestBody.getPageNumber());
        }
        if(newUpdateBookRequestBody.getPublicationYear() != 0) {
            existingBookEntity.setPublicationYear(newUpdateBookRequestBody.getPublicationYear());
        }

        bookRepository.save(existingBookEntity);
        return existingBookEntity;

    }

    public void deleteAllBooks(){
        bookRepository.deleteAll();
    }


}
