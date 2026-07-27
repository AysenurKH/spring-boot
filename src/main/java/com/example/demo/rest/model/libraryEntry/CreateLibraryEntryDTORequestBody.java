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

    // Client does not send an entire user object with the request, sends just the ID.
    @NotNull(message = "User ID cannot be empty")
    private Long userId;

    @NotNull(message = "Book ID cannot be empty")
    private Long bookId;

    @NotNull(message = "Reading status cannot be empty")
    private ReadingStatus readingStatus;

    private String review;

    private int rating;
    /*
    Not accepting LocalDateTime in the request body. Instead, using the hibernate's @CreationTimestamp in the entity.
    We construct the dateAdded in the service, when we call .save() on the repository, hibernate creates the LocalDateTime.
    @NotNull(message = "Date added to library cannot be empty")
    private LocalDateTime dateAdded;
    */
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;

}
