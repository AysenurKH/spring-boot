package com.example.demo.rest.model.libraryEntry;

import com.example.demo.rest.model.book.BookDTO;
import com.example.demo.service.repository.model.BookEntity;
import com.example.demo.service.repository.model.LibraryEntryEntity;
import com.example.demo.service.repository.model.ReadingStatus;
import com.example.demo.service.repository.model.UserEntity;

import java.time.LocalDateTime;

public record LibraryEntryDTO(
        Long id,
        Long userId,
        String username,
        BookDTO bookDTO,
        ReadingStatus readingStatus,
//        String review,
//        int rating,
        LocalDateTime dateAdded,
        LocalDateTime startedAt,
        LocalDateTime finishedAt) {

    // entity to dto conversion
    public LibraryEntryDTO(LibraryEntryEntity libraryEntryEntity){
        this(libraryEntryEntity.getId(),
                libraryEntryEntity.getUser().getId(),
                libraryEntryEntity.getUser().getUsername(),
                new BookDTO(libraryEntryEntity.getBook()),
                libraryEntryEntity.getReadingStatus(),
//                libraryEntryEntity.getReview(),
//                libraryEntryEntity.getRating(),
                libraryEntryEntity.getDateAdded(),
                libraryEntryEntity.getStartedAt(),
                libraryEntryEntity.getFinishedAt());
    }


}
