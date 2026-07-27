package com.example.demo.service.repository.model;

import com.example.demo.rest.model.user.CreateUserRequestBody;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
// Could not use the word "user" as a table name , it's strictly protected in PostgreSQL apparently
@Table(name = "appUser")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, unique = true)
    @Size (min=4, max = 20, message = "Username must be between 4 and 20 characters")
    private String username;

    @Column (nullable = false, unique = true)
    private String email;

    @Column (nullable = false)
    @Size (min=6, message = "Password must be at least 5 characters.")
    private String password;

    public UserEntity(Long id, String username, String email, String password) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public UserEntity(CreateUserRequestBody createUserRequestBody) {
        this.id = createUserRequestBody.getId();
        this.username = createUserRequestBody.getUsername();
        this.email = createUserRequestBody.getEmail();
        this.password = createUserRequestBody.getPassword();
    }

    public UserEntity(){}

}
