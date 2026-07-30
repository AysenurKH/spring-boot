package com.example.demo.service.repository;

import com.example.demo.service.repository.model.ReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<ReviewEntity, Long> {
    Optional<ReviewEntity> findByBook_idAndUser_Id(Long bookId, Long userId);
    List<ReviewEntity> findByUser_Id(Long userId);
}
