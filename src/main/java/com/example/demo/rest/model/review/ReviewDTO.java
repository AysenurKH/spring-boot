package com.example.demo.rest.model.review;

import com.example.demo.service.repository.model.ReviewEntity;

import java.time.LocalDateTime;

public record ReviewDTO(
        Long id,
        Long userId,
        Long bookId,
        String reviewTitle,
        String reviewText,
        int rating,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public ReviewDTO(ReviewEntity reviewEntity){
        this(reviewEntity.getId(),
                reviewEntity.getUser().getId(),
                reviewEntity.getBook().getId(),
                reviewEntity.getReviewTitle(),
                reviewEntity.getReviewText(),
                reviewEntity.getRating(),
                reviewEntity.getCreatedAt(),
                reviewEntity.getUpdatedAt());
    }

}
