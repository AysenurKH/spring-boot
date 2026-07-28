package com.example.demo.service;

import com.example.demo.rest.exceptions.AllFieldsOfRequestBodyEmptyException;
import com.example.demo.rest.exceptions.book.BookNotFoundException;
import com.example.demo.rest.exceptions.libraryEntity.LibraryEntryForUserNotFoundException;
import com.example.demo.rest.exceptions.libraryEntity.LibraryEntryNotFoundException;
import com.example.demo.rest.exceptions.libraryEntity.UserAlreadyHasBookInLibraryException;
import com.example.demo.rest.exceptions.user.UserNotFoundException;
import com.example.demo.rest.model.libraryEntry.*;
import com.example.demo.service.repository.BookRepository;
import com.example.demo.service.repository.LibraryEntryRepository;
import com.example.demo.service.repository.UserRepository;
import com.example.demo.service.repository.model.BookEntity;
import com.example.demo.service.repository.model.LibraryEntryEntity;
import com.example.demo.service.repository.model.UserEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LibraryEntryService {

    private final LibraryEntryRepository libraryRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final BookService bookService;
    private final UserService userService;

    public LibraryEntryService(LibraryEntryRepository libraryRepository, BookRepository bookRepository, UserRepository userRepository, BookService bookService, UserService userService){
        this.libraryRepository = libraryRepository;
        this.bookRepository= bookRepository;
        this.userRepository =userRepository;
        this.bookService = bookService;
        this.userService = userService;
    }


    public LibraryEntryEntity createLibraryEntry(CreateLibraryEntryDTORequestBody libraryEntry) {
        //check if a library entry with the same book and user exists first, if so throw "user already has this book in library" exception.
        Long userId = libraryEntry.getUserId();
        Long bookId = libraryEntry.getBookId();

            /*
             why does this not work without the underscores?
                Underscore tells spring to enter objects and compare their id properties.
                When traversing nested entity properties in derived method names, "_" makes the traversal point explicit.
                Book_Id : libraryEntity.book.id
             */
        /*
        This is a bad way to check it: imagine if POST is sent twice. Two requests a re handled in the order where one has fetched the current DB, another thread comes and creates
        and identical record.
        The database can still accept duplicate data. This is not good enough way to check it. Evil people or evil teammates can screw it up. Also me.
        In order to prevent having to implement same duplication avoiding logic in different places, the uniqueness validation must be done at the database level.
         */
        Optional<LibraryEntryEntity> optinalEntity = libraryRepository.findByBook_IdAndUser_Id(bookId, userId);
        if(optinalEntity.isPresent()){
            throw new UserAlreadyHasBookInLibraryException(userId, bookId);
        }

        //GET BOOK AND USER:
        BookEntity bookEntity = bookService.getBookById(libraryEntry.getBookId());
        UserEntity userEntity = userService.getUserById(libraryEntry.getUserId());

        LibraryEntryEntity libraryEntryEntity = new LibraryEntryEntity(bookEntity, userEntity, libraryEntry.getReadingStatus());

        return libraryRepository.save(libraryEntryEntity);
    }


    public List<LibraryEntryEntity> getAllLibraryEntries() {
        return libraryRepository.findAll();
    }


    public List<LibraryEntryEntity> getAllLibraryEntriesByUser(Long userId){
        if(!userRepository.existsById(userId)){
            throw new UserNotFoundException(userId);
        }

        List<LibraryEntryEntity> entityList = libraryRepository.findLibraryEntryEntitiesByUser_Id(userId);

        if(entityList.isEmpty()){
            throw new LibraryEntryForUserNotFoundException(userId);
        }
        /*
        List<LibraryEntryEntity> libraryEntryEntityList = new ArrayList<>();
        for(LibraryEntryEntity entity : libraryEntryEntities){
            libraryEntryEntityList.add(entity);
        }
        return libraryEntryEntityList;

        --- all of this can be replaced by:
        */
        return entityList;
    }


    public LibraryEntryEntity updateReadingStatus(UpdateLibraryEntryReadingStatusRequestBody requestBody, Long libraryEntryId){
        Optional<LibraryEntryEntity> optionalEntity = libraryRepository.findById(libraryEntryId);
        // does it make sense to throw library entry not found exception?
        LibraryEntryEntity existingEntity = optionalEntity.orElseThrow(() -> new LibraryEntryNotFoundException(libraryEntryId));

        /*
        --------> I feel like it is unnecessary to check for empty req body fields. First of all, why are we even checking for rating?
                    Secondly, the bookId and userId can be obtained from the libraryEntryId, they don't need to be sent through the req. body
                    Lastly, checking if readingStatus is null is unnecessary because we already have validations set into the req. body class and
                    the @Valid annotation in the controller method. So we delete this.

        // I don't check for startedAt and finishedAt bc they are nullaböl
        if (requestBody.getUserId() == null &&
                requestBody.getBookId() == null &&
                requestBody.getReadingStatus() == null &&
                requestBody.getRating() == 0
        ) {
            throw new AllFieldsOfRequestBodyEmptyException();
        }
        */

        existingEntity.setReadingStatus(requestBody.getReadingStatus());
        return libraryRepository.save(existingEntity);
    }


    public LibraryEntryEntity addOrUpdateReview(UpdateLibraryEntryReviewRequestBody requestBody, Long libraryEntryId) {
        Optional<LibraryEntryEntity> optionalEntity = libraryRepository.findById(libraryEntryId);
        LibraryEntryEntity entity = optionalEntity.orElseThrow(() -> new LibraryEntryNotFoundException(libraryEntryId));

        /*
        --- I tried deleting the reviews like this but this did not work. I get 400 bad req. back if I set the req. body:
                "review": ""
                or empty.
            Why does this not work?

        if(requestBody.getReview().isEmpty()){
            entity.setReview(null);
            return libraryRepository.save(entity);
        }
        */


        entity.setReview(requestBody.getReview());
        return libraryRepository.save(entity);
    }


    public LibraryEntryEntity deleteReview(Long libraryEntryId){
        Optional<LibraryEntryEntity> optionalEntity = libraryRepository.findById(libraryEntryId);
        LibraryEntryEntity entity = optionalEntity.orElseThrow(() -> new LibraryEntryNotFoundException(libraryEntryId));

        entity.setReview(null);
        return libraryRepository.save(entity);
    }


    /*
        For updating rating, the rating can be unset (0 stars) or set (1, 2, 3, 4, 5 stars).
        1: I hated it
        2: I disliked it
        3: It was okay, meh
        4: It was good
        5: It was exceptional
                    0: Not rated yet

        The default value of the rating is 0 (when it is left as null when adding a book to the library).
        If a book has a rating of 0, it is UNRATED.

        I want the user to be able to rate the book from 1-5, change their previous rating, and also clear their rating.
        The rating will be a 5 star clickable stars. Maybe a separate button with the text "clear" to remove rating.
        Do I need to do clearing the rating, and setting/updating the rating differently?
     */
    public LibraryEntryEntity addOrUpdateRating(UpdateLibraryEntryRatingRequestBody requestBody, Long libraryEntryId) {
        Optional<LibraryEntryEntity> optionalEntity = libraryRepository.findById(libraryEntryId);
        LibraryEntryEntity entity = optionalEntity.orElseThrow(() -> new LibraryEntryNotFoundException(libraryEntryId));

        entity.setRating(requestBody.getRating());
        return libraryRepository.save(entity);
    }


    public LibraryEntryEntity deleteRating(Long libraryEntryId){
        Optional<LibraryEntryEntity> optionalEntity = libraryRepository.findById(libraryEntryId);
        LibraryEntryEntity entity = optionalEntity.orElseThrow(() -> new LibraryEntryNotFoundException(libraryEntryId));

        entity.setRating(0);
        return libraryRepository.save(entity);
    }




}
