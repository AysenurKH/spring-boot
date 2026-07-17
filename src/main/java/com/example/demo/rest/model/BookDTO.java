package com.example.demo.rest.model;

import com.example.demo.service.repository.model.BookEntity;

public record BookDTO(
        Long id,
        String author,
        String title,
        int pageNumber) {

    public BookDTO(BookEntity bookEntity) {
        this(bookEntity.getId(), bookEntity.getAuthor(),bookEntity.getTitle(),bookEntity.getPageNumber());
    }

    public BookDTO(CreateBookDTORequest createBookDTORequest) {
        this(createBookDTORequest.getId(), createBookDTORequest.getAuthor(),createBookDTORequest.getTitle(),createBookDTORequest.getPageNumber());
    }
}
