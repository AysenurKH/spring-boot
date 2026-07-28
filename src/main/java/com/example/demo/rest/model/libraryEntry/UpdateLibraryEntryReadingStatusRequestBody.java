package com.example.demo.rest.model.libraryEntry;
import com.example.demo.service.repository.model.ReadingStatus;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class UpdateLibraryEntryReadingStatusRequestBody {

    //@NotEmpty(message = "ReadingStatus cannot be empty.")
    // enum cannot have the constraint "@NotEmpty" -> has to be @NotNull
    @NotNull(message = "ReadingStatus cannot be empty.")
    private ReadingStatus readingStatus;

}
