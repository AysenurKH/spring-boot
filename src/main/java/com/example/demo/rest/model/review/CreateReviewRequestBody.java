package com.example.demo.rest.model.review;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.lang.annotation.Native;
import java.time.LocalDateTime;

@Getter
@Setter
public class CreateReviewRequestBody {
    private Long id;

    @NotNull
    private Long userId;

    @NotNull
    private Long bookId;

    @NotNull
    private String reviewTitle;

    @NotNull
    private String reviewText;

    @NotEmpty
    private int rating;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
