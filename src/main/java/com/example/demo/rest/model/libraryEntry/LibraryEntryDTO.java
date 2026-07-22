package com.example.demo.rest.model.libraryEntry;

import com.example.demo.service.repository.model.BookEntity;
import com.example.demo.service.repository.model.LibraryEntryEntity;
import com.example.demo.service.repository.model.ReadingStatus;
import com.example.demo.service.repository.model.UserEntity;

import java.time.LocalDateTime;

public record LibraryEntryDTO(
        Long id,
        UserEntity user,
        BookEntity book,
        ReadingStatus readingStatus,
        int rating,
        LocalDateTime dateAdded,
        LocalDateTime startedAt,
        LocalDateTime finishedAt) {

    // entity to dto conversion
    public LibraryEntryDTO(LibraryEntryEntity libraryEntryEntity){
        this(libraryEntryEntity.getId(), libraryEntryEntity.getUser(), libraryEntryEntity.getBook(), libraryEntryEntity.getReadingStatus(), libraryEntryEntity.getRating(),
                libraryEntryEntity.getDateAdded(),libraryEntryEntity.getStartedAt(),libraryEntryEntity.getFinishedAt());
    }

    // req.body dto to response dto conversion
    public LibraryEntryDTO(CreateLibraryEntryDTORequestBody createLibraryEntryDTORequestBody){
        this(createLibraryEntryDTORequestBody.getId(), createLibraryEntryDTORequestBody.getUser(), createLibraryEntryDTORequestBody.getBook(),createLibraryEntryDTORequestBody.getReadingStatus(),
                createLibraryEntryDTORequestBody.getRating(), createLibraryEntryDTORequestBody.getDateAdded(), createLibraryEntryDTORequestBody.getStartedAt(), createLibraryEntryDTORequestBody.getFinishedAt());
    }





}
