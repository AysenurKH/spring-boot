package com.example.demo.rest.controller;

import com.example.demo.rest.model.libraryEntry.*;
import com.example.demo.service.LibraryEntryService;
import com.example.demo.service.repository.model.LibraryEntryEntity;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.springframework.http.ResponseEntity.status;

@RestController
@RequestMapping("/libraryentry")
public class LibraryEntryController {

    private final LibraryEntryService libraryEntryService;

    public LibraryEntryController(LibraryEntryService libraryEntryService){
        this.libraryEntryService= libraryEntryService;
    }

    @PostMapping
    public ResponseEntity<LibraryEntryDTO> createLibraryEntry(@RequestBody CreateLibraryEntryRequestBody request){
        LibraryEntryEntity libraryEntryEntity = libraryEntryService.createLibraryEntry(request);
        LibraryEntryDTO libraryEntryDTO = new LibraryEntryDTO(libraryEntryEntity);
        return status(201).body(libraryEntryDTO);
    }

    @GetMapping
    // http://localhost:8080/libraryentry?userID=3
    public ResponseEntity<List<LibraryEntryDTO>> getLibraryEntries(@RequestParam("userID") Optional<String> queryParam){
        if(queryParam.isPresent()){
            System.out.println("QUERY PARAM EXISTS");
            // Long.valueOf() takes a string, converts to a Long object and returns it.
            List<LibraryEntryEntity> listOfLibraryEntriesByUser = libraryEntryService.getAllLibraryEntriesByUser(Long.valueOf(queryParam.get()));
            List<LibraryEntryDTO> dtoList = new ArrayList<>();
            for(LibraryEntryEntity libraryEntry : listOfLibraryEntriesByUser){
                LibraryEntryDTO libraryEntryDTO = new LibraryEntryDTO(libraryEntry);
                dtoList.add(libraryEntryDTO);
            }
            return status(200).body(dtoList);

        } else {
            List<LibraryEntryEntity> listOfLibraryEntries = libraryEntryService.getAllLibraryEntries();
            List<LibraryEntryDTO> dtoList = new ArrayList<>();
            for(LibraryEntryEntity libraryEntry : listOfLibraryEntries){
                LibraryEntryDTO libraryEntryDTO = new LibraryEntryDTO(libraryEntry);
                dtoList.add(libraryEntryDTO);
            }
            return status(200).body(dtoList);
        }
    }


    //update reading status
    @PatchMapping("/{libraryEntryId}/readingStatus")
    public ResponseEntity<LibraryEntryDTO> updateReadingStatus(@RequestBody @Valid UpdateLibraryEntryReadingStatusRequestBody requestBody, @PathVariable Long libraryEntryId){
        LibraryEntryEntity updatedEntity = libraryEntryService.updateReadingStatus(requestBody, libraryEntryId);
        return ResponseEntity.status(200).body(new LibraryEntryDTO(updatedEntity));
    }


}
