package com.example.demo.rest.model.author;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateAuthorRequestBody {

    @NotNull
    private Long id;

    @NotBlank
    private String fullName;

    @NotBlank
    private String nationalityCountry;
}
