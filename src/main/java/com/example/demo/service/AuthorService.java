package com.example.demo.service;

import com.example.demo.rest.exceptions.author.AuthorNotFoundException;
import com.example.demo.service.repository.AuthorRepository;
import com.example.demo.service.repository.model.AuthorEntity;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.Optional;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository){
        this.authorRepository = authorRepository;
    }

    public AuthorEntity getAuthorById(Long id){
        Optional<AuthorEntity> optionalEntity = authorRepository.findById(id);
        AuthorEntity authorEntity = optionalEntity.orElseThrow(() -> new AuthorNotFoundException(id));
        return authorEntity;
    }

}
