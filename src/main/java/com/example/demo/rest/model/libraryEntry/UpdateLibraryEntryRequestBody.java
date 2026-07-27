package com.example.demo.rest.model.libraryEntry;

import com.example.demo.service.repository.model.ReadingStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UpdateLibraryEntryRequestBody {
    private Long id;
    private Long userId;
    private Long bookId;
    private ReadingStatus readingStatus;
    private String review;
    private int rating;
    /*
    Not updatable
    private LocalDateTime dateAdded;
    */
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;
}
