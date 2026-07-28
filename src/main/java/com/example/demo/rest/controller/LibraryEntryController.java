package com.example.demo.rest.controller;

import com.example.demo.rest.model.libraryEntry.CreateLibraryEntryDTORequestBody;
import com.example.demo.rest.model.libraryEntry.LibraryEntryDTO;
import com.example.demo.rest.model.libraryEntry.UpdateLibraryEntryRequestBody;
import com.example.demo.service.LibraryEntryService;
import com.example.demo.service.repository.model.LibraryEntryEntity;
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
    public ResponseEntity<LibraryEntryDTO> createLibraryEntry(@RequestBody CreateLibraryEntryDTORequestBody request){
        LibraryEntryEntity libraryEntryEntity = libraryEntryService.createLibraryEntry(request);
        LibraryEntryDTO libraryEntryDTO = new LibraryEntryDTO(libraryEntryEntity);
        return status(201).body(libraryEntryDTO);
    }

    @GetMapping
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

//    @GetMapping
//    public ResponseEntity<List<LibraryEntryDTO>> getAllLibraryEntriesByUser(@RequestParam Long userId){
//        List<LibraryEntryEntity> listOfBooks = libraryEntryService.getAllLibraryEntriesByUser(userId);
//        List<LibraryEntryDTO> dtoList = new ArrayList<>();
//        for(LibraryEntryEntity entity : listOfBooks){
//            LibraryEntryDTO libraryEntryDTO = new LibraryEntryDTO(entity);
//            dtoList.add(libraryEntryDTO);
//        }
//        return ResponseEntity.status(200).body(dtoList);
//    }

    //update reading status
    /*
     * Reading status is non-nullable. It is set by the user when adding a book to the library.
     * No need for default values to give user flexibility.
     * Now it should be possible to update the reading status, which will be a PATCH request.
     */

    @PatchMapping("/{libraryEntryId}")
    //the path id here is the id of the libraryentry? is that ok
    public ResponseEntity<LibraryEntryDTO> updateReadingStatus(@RequestBody UpdateLibraryEntryRequestBody requestBody, @PathVariable Long libraryEntryId){
        LibraryEntryEntity updatedEntity = libraryEntryService.updateReadingStatus(requestBody, libraryEntryId);
        return ResponseEntity.status(200).body(new LibraryEntryDTO(updatedEntity));
    }

//    //update/add review
//    @PatchMapping
//    public ResponseEntity<LibraryEntryDTO> addOrUpdateReview(@RequestBody UpdateLibraryEntryRequestBody requestBody, @PathVariable Long libraryEntryId){
//        LibraryEntryEntity updatedEntity = libraryEntryService.addOrUpdateReview(requestBody, libraryEntryId);
//        return ResponseEntity.status(200).body(new LibraryEntryDTO(updatedEntity));
//    }

//    //update/add rating
//    @PatchMapping
//    public ResponseEntity<LibraryEntryDTO> addOrUpdateRating(@RequestBody UpdateLibraryEntryRequestBody requestBody, @PathVariable Long libraryEntryId) {
//        LibraryEntryEntity updatedEntity = libraryEntryService.addOrUpdateRating(requestBody, libraryEntryId);
//    }

}
