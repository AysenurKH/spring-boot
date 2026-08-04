package com.example.demo.service.repository.model;

import com.example.demo.rest.model.author.CreateAuthorRequestBody;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import javax.annotation.processing.Generated;

@Getter
@Setter
@Entity
@Table(name= "author")
public class AuthorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, unique = true)
    private String fullName;

    @Column(nullable = false)
    private String nationalityCountry;

    public AuthorEntity(CreateAuthorRequestBody createAuthorRequestBody){
        this.fullName= createAuthorRequestBody.getFullName();
        this.nationalityCountry = createAuthorRequestBody.getNationalityCountry();
    }

    public AuthorEntity(){}


}
