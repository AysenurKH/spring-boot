package com.example.demo.service;

import com.example.demo.rest.exceptions.author.AuthorNotFoundException;
import com.example.demo.rest.exceptions.author.NoAuthorsInDatabaseException;
import com.example.demo.rest.model.author.CreateAuthorRequestBody;
import com.example.demo.rest.model.author.UpdateAuthorFullNameRequestBody;
import com.example.demo.rest.model.author.UpdateAuthorNationalityCountry;
import com.example.demo.service.repository.AuthorRepository;
import com.example.demo.service.repository.model.AuthorEntity;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository){
        this.authorRepository = authorRepository;
    }

    public List<AuthorEntity> getAllAuthors(){
        List<AuthorEntity> listOfAuthorEntities = authorRepository.findAll();
        if(listOfAuthorEntities.isEmpty()) {
            throw new NoAuthorsInDatabaseException();
        }
        return listOfAuthorEntities;
    }

    public AuthorEntity getAuthorById(Long id){
        Optional<AuthorEntity> optionalEntity = authorRepository.findById(id);
        AuthorEntity authorEntity = optionalEntity.orElseThrow(() -> new AuthorNotFoundException(id));
        return authorEntity;
    }

    public AuthorEntity createAuthor(CreateAuthorRequestBody requestBody){
        AuthorEntity authorEntity = new AuthorEntity(requestBody);
        return authorRepository.save(authorEntity);
    }

    public AuthorEntity updateAuthorName(UpdateAuthorFullNameRequestBody requestBody, Long id){
        AuthorEntity entity = this.getAuthorById(id);
        entity.setFullName(requestBody.getFullName());
        return authorRepository.save(entity);
    }

    public AuthorEntity updateAuthorNationality(UpdateAuthorNationalityCountry requestBody, Long id){
        AuthorEntity entity = this.getAuthorById(id);
        entity.setNationalityCountry(requestBody.getNationalityCountry());
        return authorRepository.save(entity);
    }

}
