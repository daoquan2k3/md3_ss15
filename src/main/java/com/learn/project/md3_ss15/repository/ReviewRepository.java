package com.learn.project.md3_ss15.repository;

import com.learn.project.md3_ss15.model.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findAllByProductIdOrderByCreatedDateDesc(Long productId);
}
