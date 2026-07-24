package com.example.demo.rest.controller;

import com.example.demo.rest.model.libraryEntry.CreateLibraryEntryDTORequestBody;
import com.example.demo.rest.model.libraryEntry.LibraryEntryDTO;
import com.example.demo.service.LibraryEntryService;
import com.example.demo.service.repository.model.LibraryEntryEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.http.ResponseEntity.status;

@RestController
@RequestMapping("/libraryentry")
public class LibraryEntryController {

    private final LibraryEntryService libraryEntryService;

    public LibraryEntryController(LibraryEntryService libraryEntryService){
        this.libraryEntryService= libraryEntryService;
    }

    @PostMapping
    public ResponseEntity<LibraryEntryDTO> createLibraryEntry(@RequestBody CreateLibraryEntryDTORequestBody request){
        LibraryEntryEntity libraryEntryEntity = libraryEntryService.createLibraryEntry(request);
        LibraryEntryDTO libraryEntryDTO = new LibraryEntryDTO(libraryEntryEntity);
        return status(201).body(libraryEntryDTO);
    }

    @GetMapping
    public ResponseEntity<List<LibraryEntryDTO>> getAllLibraryEntries(){
        List<LibraryEntryEntity> listOfLibraryEntries = libraryEntryService.getAllLibraryEntries();
        List<LibraryEntryDTO> dtoList = new ArrayList<>();
        for(LibraryEntryEntity libraryEntry : listOfLibraryEntries){
            LibraryEntryDTO libraryEntryDTO = new LibraryEntryDTO(libraryEntry);
            dtoList.add(libraryEntryDTO);
        }
        return status(200).body(dtoList);
    }

}
