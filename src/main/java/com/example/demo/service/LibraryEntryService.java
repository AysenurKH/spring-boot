package com.example.demo.service;

import com.example.demo.rest.exceptions.book.BookNotFoundException;
import com.example.demo.rest.exceptions.libraryEntity.LibraryEntryForUserNotFoundException;
import com.example.demo.rest.exceptions.libraryEntity.UserAlreadyHasBookInLibraryException;
import com.example.demo.rest.exceptions.user.UserNotFoundException;
import com.example.demo.rest.model.libraryEntry.CreateLibraryEntryDTORequestBody;
import com.example.demo.service.repository.BookRepository;
import com.example.demo.service.repository.LibraryEntryRepository;
import com.example.demo.service.repository.UserRepository;
import com.example.demo.service.repository.model.BookEntity;
import com.example.demo.service.repository.model.LibraryEntryEntity;
import com.example.demo.service.repository.model.UserEntity;
import org.springframework.stereotype.Service;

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

}
