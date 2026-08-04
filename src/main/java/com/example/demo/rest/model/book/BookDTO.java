package com.example.demo.rest.model.book;

import com.example.demo.rest.model.author.AuthorDTO;
import com.example.demo.service.repository.model.BookEntity;
import com.example.demo.service.repository.model.Genre;

public record BookDTO(
        Long id,
        Long isbn,
        AuthorDTO authorDTO,
        String title,
        int pageNumber,
        int publicationYear,
        Genre genre) {

    public BookDTO(BookEntity bookEntity) {
        this(bookEntity.getId(),
                bookEntity.getIsbn(),
                new AuthorDTO(bookEntity.getAuthor()),
                bookEntity.getTitle(),
                bookEntity.getPageNumber(),
                bookEntity.getPublicationYear(),
                bookEntity.getGenre());
    }

}
