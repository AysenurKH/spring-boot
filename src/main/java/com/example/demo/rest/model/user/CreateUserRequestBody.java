package com.example.demo.rest.model.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateUserRequestBody {

    private Long id;

    @NotBlank(message = "Username cannot be empty")
    @Size (min=4, max = 20, message = "Username must be between 4 and 20 characters")
    private String username;

    @NotBlank(message = "Email cannot be empty")
    private String email;

    private String role;

    @NotBlank(message = "Password cannot be empty")
    @Size(min=5, message = "Password must be at least 5 characters.")
    private String password;

}
