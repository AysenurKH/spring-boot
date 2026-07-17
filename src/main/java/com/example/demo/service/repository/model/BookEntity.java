package com.example.demo.service.repository.model;

 import com.example.demo.rest.model.CreateBookDTORequestBody;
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

    // Intended to be "WANT TO READ, CURRENTLY READING, DID NOT FINISH, FINISHED, null"
    private String readingStatus;

    public BookEntity(String title, String author, int pageNumber, int publicationYear, String readingStatus) {
        this.title = title;
        this.author = author;
        this.pageNumber = pageNumber;
        this.publicationYear = publicationYear;
        this.readingStatus = readingStatus;
    }

    public BookEntity(CreateBookDTORequestBody createBookDTORequestBody) {
        this.title = createBookDTORequestBody.getTitle();
        this.author = createBookDTORequestBody.getAuthor();
        this.pageNumber= createBookDTORequestBody.getPageNumber();
        this.publicationYear = createBookDTORequestBody.getPublicationYear();
        this.readingStatus = createBookDTORequestBody.getReadingStatus();
    }

    public BookEntity(){}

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

    public String getReadingStatus() {
        return readingStatus;
    }

    public void setReadingStatus(String readingStatus) {
        this.readingStatus = readingStatus;
    }
}
