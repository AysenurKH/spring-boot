package com.example.demo.service;
import com.example.demo.rest.exceptions.AllFieldsOfRequestBodyEmptyException;
import com.example.demo.rest.exceptions.BookNotFoundException;
import com.example.demo.rest.exceptions.DuplicateBookException;
import com.example.demo.rest.model.CreateBookDTORequestBody;
import com.example.demo.rest.model.UpdateBookDTORequestBody;
import com.example.demo.service.repository.BookRepository;
import com.example.demo.service.repository.model.BookEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service //Service is for "business logic", it interacts with the repository.
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookEntity addBook(CreateBookDTORequestBody book) {
        if (bookRepository.existsByTitle(book.getTitle())) {
            throw new DuplicateBookException();
        }

        BookEntity bookEntityToBeAdded = new BookEntity(book);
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

    public BookEntity replaceBook(CreateBookDTORequestBody newBookCreateBookDTORequestBody, Long oldBookId) {
        Optional<BookEntity> optionalBookToBeUpdated = bookRepository.findById(oldBookId);
        BookEntity bookEntityToBeUpdated = optionalBookToBeUpdated.orElseThrow(() -> new BookNotFoundException(oldBookId));

        // if I don't touch the id field, will it be populated by the old Id
        // therefore trigger an update instead of an insert?: ---> YES IT WILL BE!
        //bookEntityToBeUpdated.setId(newBookEntity.getId());

        bookEntityToBeUpdated.setAuthor(newBookCreateBookDTORequestBody.getAuthor());
        bookEntityToBeUpdated.setTitle(newBookCreateBookDTORequestBody.getTitle());
        bookEntityToBeUpdated.setPageNumber(newBookCreateBookDTORequestBody.getPageNumber());
        bookEntityToBeUpdated.setPublicationYear(newBookCreateBookDTORequestBody.getPublicationYear());
        bookEntityToBeUpdated.setReadingStatus(newBookCreateBookDTORequestBody.getReadingStatus());

        //from here on, the bookEntityToBeUpdated is the "new" book.

        bookRepository.save(bookEntityToBeUpdated);
        return bookEntityToBeUpdated;
    }

    public BookEntity updateBook(UpdateBookDTORequestBody newUpdateBookDTORequestBody, Long id) {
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
        if (newUpdateBookDTORequestBody.getAuthor() == null &&
                newUpdateBookDTORequestBody.getTitle() == null &&
                newUpdateBookDTORequestBody.getPageNumber() == 0 &&
                newUpdateBookDTORequestBody.getPublicationYear() == 0 &&
                newUpdateBookDTORequestBody.getReadingStatus() == null) {
            throw new AllFieldsOfRequestBodyEmptyException();
        }


        if (newUpdateBookDTORequestBody.getAuthor() != null) {
            existingBookEntity.setAuthor(newUpdateBookDTORequestBody.getAuthor());
        }
        if(newUpdateBookDTORequestBody.getTitle() != null) {
            existingBookEntity.setTitle(newUpdateBookDTORequestBody.getTitle());
        }

        /**
         * if(newBookEntity.getPageNumber() != null)
         * This one says the != cannot be applied to int. This is bc int is a primitive value so it can never be null.
         * However in an HTTP request body, if an int field is empty, then it evaluates to int default value of 0.
         * So I should check for 0, not null.
         * - Apparently another option is to change int to Integer, but I feel like I don't need that; since a book
         *   cannot be 0 pages in my case anyway.
         */
        if(newUpdateBookDTORequestBody.getPageNumber() != 0) {
            existingBookEntity.setPageNumber(newUpdateBookDTORequestBody.getPageNumber());
        }
        if(newUpdateBookDTORequestBody.getPublicationYear() != 0) {
            existingBookEntity.setPublicationYear(newUpdateBookDTORequestBody.getPublicationYear());
        }
        if(newUpdateBookDTORequestBody.getReadingStatus() != null) {
            existingBookEntity.setReadingStatus(newUpdateBookDTORequestBody.getReadingStatus());
        }

        bookRepository.save(existingBookEntity);
        return existingBookEntity;

    }

    public void deleteAllBooks(){
        bookRepository.deleteAll();
    }


}
