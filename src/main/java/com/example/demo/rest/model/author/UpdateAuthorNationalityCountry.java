package com.example.demo.rest.model.author;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateAuthorNationalityCountry {
    @NotBlank
    private String nationalityCountry;
}
