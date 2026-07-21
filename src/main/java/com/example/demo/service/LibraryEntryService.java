package com.example.demo.service;

import com.example.demo.service.repository.LibraryEntryRepository;
import org.springframework.stereotype.Service;

@Service
public class LibraryEntryService {

    private final LibraryEntryRepository libraryEntryRepository;

    public LibraryEntryService(LibraryEntryRepository libraryEntryRepository){
        this.libraryEntryRepository= libraryEntryRepository;
    }



}
