package com.example.demo.service.repository.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "LibraryEntry")
public class LibraryEntryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="userId", nullable = false)
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name="bookId", nullable = false)
    private BookEntity book;

    @Column(nullable = false)
    private ReadingStatus readingStatus;

    @Column(nullable = true)
    private int rating;

    @Column(nullable = true)
    private String review;

    @Column(nullable = false)
    private LocalDateTime dateAdded;

    // nullable or no? since it will be in the future, after a book is added?
    @Column
    private LocalDateTime startedAt;
    // nullable or no? since it will be in the future, after a book is added?
    @Column
    private LocalDateTime finishedAt;

    public LibraryEntryEntity(BookEntity book, UserEntity user, ReadingStatus readingStatus){
        this.book = book;
        this.user = user;
        this.readingStatus = readingStatus;
        this.dateAdded = LocalDateTime.now();
    }

    public LibraryEntryEntity(){}



    // GETTERS and SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UserEntity getUser() {
        return user;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public BookEntity getBook() {
        return book;
    }

    public void setBook(BookEntity book) {
        this.book = book;
    }

    public ReadingStatus getReadingStatus() {
        return readingStatus;
    }

    public void setReadingStatus(ReadingStatus readingStatus) {
        this.readingStatus = readingStatus;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public LocalDateTime getDateAdded() {
        return dateAdded;
    }

    public void setDateAdded(LocalDateTime dateAdded) {
        this.dateAdded = dateAdded;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getFinishedAt() {
        return finishedAt;
    }

    public void setFinishedAt(LocalDateTime finishedAt) {
        this.finishedAt = finishedAt;
    }
}
