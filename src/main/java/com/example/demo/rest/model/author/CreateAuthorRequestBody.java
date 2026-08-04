package com.example.demo.rest.model.author;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateAuthorRequestBody {

    private Long id;

    private String fullName;

    private String nationalityCountry;
}
