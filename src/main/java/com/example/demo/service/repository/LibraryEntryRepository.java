package com.example.demo.service.repository;

import com.example.demo.service.repository.model.BookEntity;
import com.example.demo.service.repository.model.LibraryEntryEntity;
import com.example.demo.service.repository.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LibraryEntryRepository extends JpaRepository<LibraryEntryEntity, Long> {
    List<LibraryEntryEntity> user(UserEntity user);
    List<LibraryEntryEntity> book(BookEntity book);
    Optional<LibraryEntryEntity> findByBook_IdAndUser_Id(Long bookId, Long userId);
    List<LibraryEntryEntity> findLibraryEntryEntitiesByUser_Id(Long userId);
    boolean existsByUser_IdAndBook_Id(Long userId, Long bookId);
}
