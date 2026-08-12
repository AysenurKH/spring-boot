package com.example.demo.rest.model.user;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UpdateUserRequestBody {

    private Long id;
    private String username;
    private String email;
    private String password;
    private String role;

}
