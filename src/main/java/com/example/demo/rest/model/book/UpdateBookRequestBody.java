package com.example.demo.rest.model.book;

import com.example.demo.service.repository.model.Genre;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateBookRequestBody {

    private Long id;
    private Long isbn;
    private String title;
    private Long authorId;
    private int pageNumber;
    private int publicationYear;
    private Genre genre;

}
