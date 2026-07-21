package com.example.demo.service.repository.model;

 import com.example.demo.rest.model.book.CreateBookDTORequestBody;
 import jakarta.persistence.*;

@Entity //This tags tells JPA that this class should be mapped to a table in db
@Table(name = "book")
public class BookEntity {

    @Id //This marks the primary key of the db table.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //Tells postgresql to generate unique value automatically,
    //GenerationType.IDENTITY is auto increment generation.
    private Long id;

    @Column(nullable = false, unique = true) //This indicates that the title column cannot be null and has to be unique.
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private int pageNumber;

    @Column(nullable = false)
    private int publicationYear;

    @Enumerated(EnumType.STRING)
    @Column(name = "genre", nullable = false)
    private Genre genre;

    public BookEntity(String title, String author, int pageNumber, int publicationYear, Genre genre) {
        this.title = title;
        this.author = author;
        this.pageNumber = pageNumber;
        this.publicationYear = publicationYear;
        this.genre = genre;
    }

    public BookEntity(CreateBookDTORequestBody createBookDTORequestBody) {
        this.title = createBookDTORequestBody.getTitle();
        this.author = createBookDTORequestBody.getAuthor();
        this.pageNumber = createBookDTORequestBody.getPageNumber();
        this.publicationYear = createBookDTORequestBody.getPublicationYear();
        this.genre = createBookDTORequestBody.getGenre();
    }

    public BookEntity() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }
}

