package com.example.demo.service.repository.model;

 import com.example.demo.rest.model.book.CreateBookRequestBody;
 import jakarta.persistence.*;
 import lombok.Getter;
 import lombok.Setter;

@Setter
@Getter
@Entity //This tags tells JPA that this class should be mapped to a table in db
@Table(name = "book")
public class BookEntity {

    @Id //This marks the primary key of the db table.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //Tells PostgreSQL to generate unique value automatically,
    //GenerationType.IDENTITY is auto increment generation.
    private Long id;

    @Column(nullable = false)
    private Long isbn;

    @Column(nullable = false, unique = true) //This indicates that the title column cannot be null and has to be unique.
    private String title;

    @ManyToOne
    @JoinColumn(name="authorId", nullable = false)
    private AuthorEntity author;

    @Column(nullable = false)
    private int pageNumber;

    @Column(nullable = false)
    private int publicationYear;

    @Enumerated(EnumType.STRING)
    @Column(name = "genre", nullable = true)
    private Genre genre;

    public BookEntity(Long isbn, String title, AuthorEntity author, int pageNumber, int publicationYear, Genre genre) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.pageNumber = pageNumber;
        this.publicationYear = publicationYear;
        this.genre = genre;
    }

    public BookEntity(CreateBookRequestBody createBookRequestBody, AuthorEntity author) {
        this.isbn = createBookRequestBody.getIsbn();
        this.title = createBookRequestBody.getTitle();
        this.author = author;
        this.pageNumber = createBookRequestBody.getPageNumber();
        this.publicationYear = createBookRequestBody.getPublicationYear();
        this.genre = createBookRequestBody.getGenre();
    }

    public BookEntity() {}

}

