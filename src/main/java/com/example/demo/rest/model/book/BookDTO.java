package com.example.demo.rest.model.book;

import com.example.demo.service.repository.model.BookEntity;

public record BookDTO(
        Long id,
        String author,
        String title,
        int pageNumber,
        int publicationYear) {

    public BookDTO(BookEntity bookEntity) {
        this(bookEntity.getId(), bookEntity.getAuthor(),bookEntity.getTitle(),bookEntity.getPageNumber(), bookEntity.getPublicationYear());
    }

    public BookDTO(CreateBookDTORequestBody createBookDTORequestBody) {
        this(createBookDTORequestBody.getId(), createBookDTORequestBody.getAuthor(), createBookDTORequestBody.getTitle(), createBookDTORequestBody.getPageNumber(), createBookDTORequestBody.getPublicationYear());
    }
}
