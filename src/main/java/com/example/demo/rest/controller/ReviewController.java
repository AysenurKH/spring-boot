package com.example.demo.rest.controller;

import com.example.demo.rest.model.review.CreateReviewRequestBody;
import com.example.demo.rest.model.review.ReviewDTO;
import com.example.demo.rest.model.review.UpdateReviewRatingRequestBody;
import com.example.demo.service.ReviewService;
import com.example.demo.service.repository.ReviewRepository;
import com.example.demo.service.repository.model.ReviewEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public ResponseEntity<ReviewDTO> createReview(@RequestBody CreateReviewRequestBody requestBody) {
        ReviewEntity reviewEntity = reviewService.createReview(requestBody);
        return ResponseEntity.status(201).body(new ReviewDTO(reviewEntity));
    }

    @GetMapping
    //http://localhost:8080/reviews?userID=3
    public ResponseEntity<List<ReviewDTO>> getReviews(@RequestParam("userID") Optional<String> queryParam) {
        List<ReviewDTO> dtoList = new ArrayList<>();

        if(queryParam.isPresent()){
            List<ReviewEntity> listOfReviewEntities = reviewService.getAllReviewsByUser(Long.valueOf(queryParam.get()));
            for(ReviewEntity entity : listOfReviewEntities) {
                dtoList.add(new ReviewDTO(entity));
            }
            return ResponseEntity.status(200).body(dtoList);
        }

        List<ReviewEntity> listOfReviewEntities = reviewService.gelAllReviews();
        for(ReviewEntity entity : listOfReviewEntities){
            dtoList.add(new ReviewDTO(entity));
        }
        return ResponseEntity.status(200).body(dtoList);
    }


    @DeleteMapping("/{reviewId}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long reviewId){
        reviewService.deleteReview(reviewId);
        return ResponseEntity.status(204).build();
    }


    @PatchMapping(("/{reviewId}"))
    public ResponseEntity<ReviewDTO> updateRating(@RequestBody UpdateReviewRatingRequestBody requestBody, @PathVariable Long reviewId){
        ReviewEntity entity = reviewService.updateRating(requestBody, reviewId);
        return ResponseEntity.status(200).body(new ReviewDTO(entity));
    }

    @PatchMapping("/{reviewId}")
    public ResponseEntity deleteRating(@PathVariable Long reviewId){
        ReviewEntity entity = reviewService.deleteRating(reviewId);
        return ResponseEntity.status(200).body(entity);
    }

















}
