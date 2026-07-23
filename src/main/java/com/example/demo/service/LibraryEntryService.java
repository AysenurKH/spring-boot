package com.example.demo.service;

import com.example.demo.rest.exceptions.book.BookNotFoundException;
import com.example.demo.rest.exceptions.user.UserNotFoundException;
import com.example.demo.rest.model.libraryEntry.CreateLibraryEntryDTORequestBody;
import com.example.demo.service.repository.BookRepository;
import com.example.demo.service.repository.LibraryEntryRepository;
import com.example.demo.service.repository.UserRepository;
import com.example.demo.service.repository.model.BookEntity;
import com.example.demo.service.repository.model.LibraryEntryEntity;
import com.example.demo.service.repository.model.UserEntity;
import org.springframework.stereotype.Service;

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
        //GET BOOK AND USER:
        BookEntity bookEntity = bookService.getBookById(libraryEntry.getBookId());
        UserEntity userEntity = userService.getUserById(libraryEntry.getUserId());

        LibraryEntryEntity libraryEntryEntity = new LibraryEntryEntity(bookEntity, userEntity, libraryEntry.getReadingStatus());

        //what is the issue? it is an entity?? huaaa
        return libraryRepository.save(libraryEntryEntity);
    }

}
