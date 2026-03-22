package com.learn.project.md3_ss15.service;

import com.learn.project.md3_ss15.model.dto.CreateReviewDTO;
import com.learn.project.md3_ss15.model.entity.Review;
import com.learn.project.md3_ss15.model.response.ApiResponse;
import com.learn.project.md3_ss15.model.response.ReviewResponse;

import java.util.List;

public interface IReviewService {
    ApiResponse<Review> addReview(CreateReviewDTO dto, String email);

    ApiResponse<List<ReviewResponse>> findByProductId(Long productId);
}
