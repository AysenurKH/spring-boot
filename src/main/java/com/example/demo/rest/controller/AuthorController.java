package com.example.demo.rest.controller;

import com.example.demo.rest.model.author.AuthorDTO;
import com.example.demo.rest.model.author.CreateAuthorRequestBody;
import com.example.demo.rest.model.author.UpdateAuthorFullNameRequestBody;
import com.example.demo.rest.model.author.UpdateAuthorNationalityCountry;
import com.example.demo.service.AuthorService;
import com.example.demo.service.repository.AuthorRepository;
import com.example.demo.service.repository.model.AuthorEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController( AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public ResponseEntity<List<AuthorDTO>> getAllAuthors() {
        List<AuthorEntity> entityList = authorService.getAllAuthors();
        List<AuthorDTO> dtoList = new ArrayList<>();

        for(AuthorEntity entity : entityList){
            dtoList.add(new AuthorDTO(entity));
        }
        return ResponseEntity.status(200).body(dtoList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorDTO> getAuthorById(@PathVariable Long id){
        AuthorEntity entity = authorService.getAuthorById(id);
        return ResponseEntity.status(200).body(new AuthorDTO(entity));
    }

    @PostMapping
    public ResponseEntity<AuthorDTO> createAuthor(@RequestBody CreateAuthorRequestBody requestBody){
        AuthorEntity entity = authorService.createAuthor(requestBody);
        return ResponseEntity.status(201).body(new AuthorDTO(entity));
    }

    @PatchMapping("/updateName/{id}")
    public ResponseEntity<AuthorDTO> updateAuthorName(@RequestBody UpdateAuthorFullNameRequestBody requestBody, @PathVariable Long id) {
        AuthorEntity entity = authorService.updateAuthorName(requestBody, id);
        return ResponseEntity.status(200).body(new AuthorDTO(entity));
    }

    @PatchMapping("/updateNationality/{id}")
    public ResponseEntity<AuthorDTO> updateAuthorNationality(@RequestBody UpdateAuthorNationalityCountry requestBody, @PathVariable Long id) {
        AuthorEntity entity = authorService.updateAuthorNationality(requestBody, id);
        return ResponseEntity.status(200).body(new AuthorDTO(entity));
    }

}
