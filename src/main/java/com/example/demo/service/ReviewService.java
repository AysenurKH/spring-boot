package com.example.demo.service;

import com.example.demo.rest.exceptions.libraryEntity.LibraryEntryForBookReviewedNotFoundException;
import com.example.demo.rest.exceptions.libraryEntity.LibraryEntryForUserNotFoundException;
import com.example.demo.rest.exceptions.review.DuplicateReviewException;
import com.example.demo.rest.exceptions.review.NoReviewsFoundException;
import com.example.demo.rest.exceptions.review.ReviewNotFoundException;
import com.example.demo.rest.exceptions.review.UserHasNoReviewsException;
import com.example.demo.rest.exceptions.user.UserNotFoundException;
import com.example.demo.rest.model.review.CreateReviewRequestBody;
import com.example.demo.rest.model.review.UpdateReviewRatingRequestBody;
import com.example.demo.service.repository.LibraryEntryRepository;
import com.example.demo.service.repository.ReviewRepository;
import com.example.demo.service.repository.UserRepository;
import com.example.demo.service.repository.model.BookEntity;
import com.example.demo.service.repository.model.ReviewEntity;
import com.example.demo.service.repository.model.UserEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookService bookService;
    private final UserService userService;
    private final UserRepository userRepository;
    private final LibraryEntryRepository libraryEntryRepository;


    public ReviewService(ReviewRepository reviewRepository, BookService bookService, UserService userService, UserRepository userRepository, LibraryEntryRepository libraryEntryRepository){
        this.reviewRepository=reviewRepository;
        this.bookService = bookService;
        this.userService = userService;
        this.userRepository=userRepository;
        this.libraryEntryRepository = libraryEntryRepository;
    }


    public ReviewEntity createReview(CreateReviewRequestBody requestBody){

        Long userId = requestBody.getUserId();
        Long bookId = requestBody.getBookId();

        Optional<ReviewEntity> optionalReview = reviewRepository.findByBook_idAndUser_Id(bookId, userId);
        if(optionalReview.isPresent()){
            throw new DuplicateReviewException(bookId, userId);
        }

        // Checking to see if the user has the book in their library before they can create a review
        if(!libraryEntryRepository.existsByUser_IdAndBook_Id(requestBody.getUserId(), requestBody.getBookId())){
            throw new LibraryEntryForBookReviewedNotFoundException(requestBody.getUserId(), requestBody.getBookId());
        }

        BookEntity bookEntity = bookService.getBookById(requestBody.getBookId());
        UserEntity userEntity = userService.getUserById(requestBody.getUserId());

        ReviewEntity reviewEntity = new ReviewEntity(bookEntity, userEntity);
        reviewEntity.setReviewTitle(requestBody.getReviewTitle());
        reviewEntity.setReviewText(requestBody.getReviewText());
        reviewEntity.setRating(requestBody.getRating());

        return reviewRepository.save(reviewEntity);
    }


    public List<ReviewEntity> getAllReviewsByUser(Long userId){

        if(!userRepository.existsById(userId)){
            throw new UserNotFoundException(userId);
        }

        List<ReviewEntity> reviewList = reviewRepository.findByUser_Id(userId);

        if(reviewList.isEmpty()){
            throw new UserHasNoReviewsException(userId);
        }
        return reviewList;
    }


    public List<ReviewEntity> gelAllReviews(){
        List<ReviewEntity> reviewList = reviewRepository.findAll();
        if(reviewList.isEmpty()){
            throw new NoReviewsFoundException();
        }
        return reviewList;
    }

    public void deleteReview(Long reviewId){
        reviewRepository.deleteById(reviewId);
    }


    public ReviewEntity updateRating(UpdateReviewRatingRequestBody requestBody, Long reviewId) {
        Optional<ReviewEntity> optionalEntity = reviewRepository.findById(reviewId);
        ReviewEntity entity = optionalEntity.orElseThrow(() -> new ReviewNotFoundException(reviewId));
        entity.setRating(requestBody.getRating());
        return reviewRepository.save(entity);
    }

    public ReviewEntity deleteRating(Long reviewId) {
        Optional<ReviewEntity> optionalEntity = reviewRepository.findById(reviewId);
        ReviewEntity entity = optionalEntity.orElseThrow(() -> new ReviewNotFoundException(reviewId));
        entity.setRating(0);
        return reviewRepository.save(entity);
    }
}
