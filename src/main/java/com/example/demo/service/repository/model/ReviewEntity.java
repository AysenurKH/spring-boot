package com.example.demo.service.repository.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "Review",
uniqueConstraints = {@UniqueConstraint(columnNames = {"user_id", "book_id"})})
public class ReviewEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "userId", nullable = false)
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "bookId", nullable = false)
    private BookEntity book;

    @Column(nullable = false)
    private String reviewTitle;

    @Column(nullable = false)
    private String reviewText;

    @Column(nullable = false)
    private int rating;

    @Column(nullable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime updatedAt;

    public ReviewEntity(BookEntity book, UserEntity user){
        this.book=book;
        this.user = user;
    }

    public ReviewEntity() {}

    @PreUpdate
    public void updateUpdatedAt(){
        this.updatedAt = LocalDateTime.now();
    }

}
