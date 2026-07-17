package com.example.demo.service.repository;
import com.example.demo.service.repository.model.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


/*
 *  We will use this repository for CRUD on Book.
 * The JpaRepository interface provides CRUD operations, by extending it we will inherit
 * methods like saveAndFlush(): Saves an entity and flushes changes instantly.
 * getReferenceById(ID id), deletenyid()...
 */

public interface BookRepository extends JpaRepository<BookEntity, Long> {

//    @Query("select * from books where author = ?")
//    List<BookEntity> getAllBooksByAuthor(String author);
    boolean existsByTitle(String title);
}
