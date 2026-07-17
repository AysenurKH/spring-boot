package com.example.demo.rest.model;

import com.example.demo.service.repository.model.BookEntity;

public record BookDTO(
        Long id,
        String author,
        String title,
        int pageNumber,
        int publicationYear,
        String readingStatus) {

    public BookDTO(BookEntity bookEntity) {
        this(bookEntity.getId(), bookEntity.getAuthor(),bookEntity.getTitle(),bookEntity.getPageNumber(), bookEntity.getPublicationYear(), bookEntity.getReadingStatus());
    }

    public BookDTO(CreateBookDTORequestBody createBookDTORequestBody) {
        this(createBookDTORequestBody.getId(), createBookDTORequestBody.getAuthor(), createBookDTORequestBody.getTitle(), createBookDTORequestBody.getPageNumber(), createBookDTORequestBody.getPublicationYear(), createBookDTORequestBody.getReadingStatus());
    }
}
