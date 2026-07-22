package com.example.demo.rest.model.libraryEntry;

import com.example.demo.service.repository.model.BookEntity;
import com.example.demo.service.repository.model.ReadingStatus;
import com.example.demo.service.repository.model.UserEntity;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class CreateLibraryEntryDTORequestBody {

    private Long id;

    @NotNull(message = "User ID cannot be empty")
    private UserEntity user;

    @NotNull(message = "Book ID cannot be empty")
    private BookEntity book;

    @NotNull(message = "Reading status cannot be empty")
    private ReadingStatus readingStatus;

    private int rating;

    @NotNull(message = "Date added to library cannot be empty")
    private LocalDateTime dateAdded;
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;

}
