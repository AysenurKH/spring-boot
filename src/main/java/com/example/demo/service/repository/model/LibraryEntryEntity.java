package com.example.demo.service.repository.model;

import com.example.demo.rest.model.libraryEntry.CreateLibraryEntryDTORequestBody;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Table(name = "LibraryEntry",
uniqueConstraints = {@UniqueConstraint(columnNames = {"book_id", "user_id"})})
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
    @Min(value=0)
    @Max(value=5)
    private int rating;

    @Column(nullable = true)
    private String review;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime dateAdded;

    @Column
    private LocalDateTime startedAt;

    @Column
    private LocalDateTime finishedAt;

    public LibraryEntryEntity(BookEntity book, UserEntity user, ReadingStatus readingStatus){
        this.book = book;
        this.user = user;
        this.readingStatus = readingStatus;
    }

    public LibraryEntryEntity(){}


}
