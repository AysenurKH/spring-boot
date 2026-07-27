package com.example.demo.rest.exceptions;
import com.example.demo.rest.exceptions.book.BookNotFoundException;
import com.example.demo.rest.exceptions.book.DuplicateBookException;
import com.example.demo.rest.exceptions.libraryEntity.LibraryEntryForUserNotFoundException;
import com.example.demo.rest.exceptions.libraryEntity.LibraryEntryNotFoundException;
import com.example.demo.rest.exceptions.libraryEntity.UserAlreadyHasBookInLibraryException;
import com.example.demo.rest.exceptions.user.DuplicateUserByEmailException;
import com.example.demo.rest.exceptions.user.DuplicateUserByUsernameException;
import com.example.demo.rest.exceptions.user.UserNotFoundException;
import org.apache.tomcat.jni.Library;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
//@RestControllerAdvice is like magic that tells spring to do whatever is defined here "handleBookNotFound" if a BookNotFoundException is thrown
@RestControllerAdvice
public class GlobalExceptionHandler {

    // --------------------
    //       BOOK
    // --------------------

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleBookNotFound(BookNotFoundException exception) {

        // Building my own custom error response
        ErrorResponse errorResponse = new ErrorResponse(
                Instant.now(),
                HttpStatus.NOT_FOUND.value(),
                // status code: 200, 400
                // reason phase: OK, NOT FOUND
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                exception.getMessage()
        );

        return ResponseEntity.status(404).body(errorResponse);
    }

    @ExceptionHandler(DuplicateBookException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateBook(DuplicateBookException exception){
        ErrorResponse errorResponse = new ErrorResponse(
                Instant.now(),
                HttpStatus.CONFLICT.value(),
                // status code: 200, 400
                // reason phase: OK, NOT FOUND
                HttpStatus.CONFLICT.getReasonPhrase(),
                exception.getMessage()
        );
        return ResponseEntity.status(409).body(errorResponse);
    }

    @ExceptionHandler(AllFieldsOfRequestBodyEmptyException.class)
    public ResponseEntity<ErrorResponse> handleAllFieldsOfRequestBodyEmpty(AllFieldsOfRequestBodyEmptyException exception) {
        ErrorResponse errorResponse = new ErrorResponse(
                Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                exception.getMessage()
        );
        return  ResponseEntity.status(400).body(errorResponse);
    }

    // --------------------
    //       USER
    // --------------------

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFound(UserNotFoundException exception){
        ErrorResponse errorResponse = new ErrorResponse(
                Instant.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                exception.getMessage()
        );
        return ResponseEntity.status(404).body(errorResponse);
    }

    @ExceptionHandler(DuplicateUserByUsernameException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateUserByUsername(DuplicateUserByUsernameException exception){
        ErrorResponse errorResponse = new ErrorResponse(
                Instant.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                exception.getMessage()
        );
        return ResponseEntity.status(409).body(errorResponse);
    }

    @ExceptionHandler(DuplicateUserByEmailException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateUserByEmail(DuplicateUserByEmailException exception){
        ErrorResponse errorResponse = new ErrorResponse(
                Instant.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONTINUE.getReasonPhrase(),
                exception.getMessage()
        );
        return ResponseEntity.status(409).body(errorResponse);
    }

    // --------------------
    //    LIBRARY ENTRY
    // --------------------

    @ExceptionHandler(UserAlreadyHasBookInLibraryException.class)
    public ResponseEntity<ErrorResponse> handleUserAlreadyHasBookInLibrary(UserAlreadyHasBookInLibraryException exception){
        ErrorResponse errorResponse = new ErrorResponse(
                Instant.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                exception.getMessage()
        );
        return ResponseEntity.status(409).body(errorResponse);
    }

    @ExceptionHandler(LibraryEntryForUserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleLibraryEntryForUserNotFound(LibraryEntryForUserNotFoundException exception){
        ErrorResponse errorResponse = new ErrorResponse(
                Instant.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                exception.getMessage()
        );
        return ResponseEntity.status(404).body(errorResponse);
    }

    @ExceptionHandler(LibraryEntryNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleLibraryEntryNotFound(LibraryEntryNotFoundException exception){
        ErrorResponse errorResponse = new ErrorResponse(
                Instant.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                exception.getMessage()
        );
        return ResponseEntity.status(404).body(errorResponse);
    }

}
