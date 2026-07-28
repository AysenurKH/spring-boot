package com.example.demo.rest.model.libraryEntry;

import com.example.demo.service.repository.model.ReadingStatus;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter

public class UpdateLibraryEntryRatingRequestBody {

    //@NotNull annotation here won't work since this is a primitive int? Should I just swap to Integer?
    @NotNull(message = "Rating cannot be empty.")
    @Min(value = 1, message = "Rating has to be between 1 and 5 stars.")
    @Max(value = 5, message = "Rating has to be between 1 and 5 stars.")
    private int rating;

}
