package com.example.demo.rest.model.book;

import com.example.demo.service.repository.model.Genre;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateBookRequestBody {

    private Long id;

    @NotNull(message = "Book ISBN cannot be empty")
    private Long isbn;

    @NotBlank(message = "Book title cannot be empty")
    private String title;

    @NotBlank(message = "Book author cannot be empty")
    private String author;

    @NotEmpty(message = "Book page number cannot be empty")
    private int pageNumber;

    @NotEmpty(message = "Book publication year cannot be empty")
    private int publicationYear;

    @NotNull(message = "Book genre cannot be empty")
    private Genre genre;


}
