package com.example.demo.rest.model.author;

import com.example.demo.service.repository.model.AuthorEntity;

public record AuthorDTO(
        Long id,
        String fullName,
        String nationalityCounty
) {

    public AuthorDTO(AuthorEntity entity){
        this(entity.getId(),
                entity.getFullName(),
                entity.getNationalityCountry());
    }
}
