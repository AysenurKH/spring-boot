package com.example.demo.service.repository;

import com.example.demo.service.repository.model.LibraryEntryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryEntryRepository extends JpaRepository<LibraryEntryEntity, Long> {
}
