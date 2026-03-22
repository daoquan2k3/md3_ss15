package com.learn.project.md3_ss15.controller;

import com.learn.project.md3_ss15.model.dto.CreateReviewDTO;
import com.learn.project.md3_ss15.model.entity.Review;
import com.learn.project.md3_ss15.model.response.ApiResponse;
import com.learn.project.md3_ss15.service.IReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/v1/reviews")
@RequiredArgsConstructor
public class ReviewController {
    private final IReviewService reviewService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<ApiResponse<Review>> create(@Valid @RequestBody CreateReviewDTO dto, Principal principal) {
        return ResponseEntity.ok(reviewService.addReview(dto, principal.getName()));
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<?> getByProduct(@PathVariable Long productId) {
        return ResponseEntity.ok(reviewService.findByProductId(productId));
    }
}
