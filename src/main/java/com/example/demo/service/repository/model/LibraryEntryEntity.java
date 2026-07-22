package com.example.demo.service.repository.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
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

    @Column
    private LocalDateTime startedAt;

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

}
