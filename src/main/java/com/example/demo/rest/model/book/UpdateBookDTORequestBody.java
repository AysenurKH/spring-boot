package com.example.demo.rest.model.book;

import com.example.demo.service.repository.model.Genre;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateBookDTORequestBody {

    private Long id;
    private String title;
    private String author;
    private int pageNumber;
    private int publicationYear;
    private Genre genre;

}
