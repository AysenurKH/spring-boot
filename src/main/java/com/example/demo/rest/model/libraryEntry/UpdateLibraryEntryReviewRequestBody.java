package com.example.demo.rest.model.libraryEntry;

import com.example.demo.service.repository.model.ReadingStatus;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UpdateLibraryEntryReviewRequestBody {

    @NotEmpty(message = "Review cannot be empty.")
    private String review;
}
