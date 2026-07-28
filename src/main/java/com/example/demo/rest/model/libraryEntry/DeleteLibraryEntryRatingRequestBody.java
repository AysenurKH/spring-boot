package com.example.demo.rest.model.libraryEntry;

import com.example.demo.service.repository.model.ReadingStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.time.LocalDateTime;
@Getter
@Setter

public class DeleteLibraryEntryRatingRequestBody {


    private int rating = 0;

}
