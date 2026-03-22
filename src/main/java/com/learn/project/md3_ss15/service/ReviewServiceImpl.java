package com.learn.project.md3_ss15.service;

import com.learn.project.md3_ss15.exception.BaseCustomException;
import com.learn.project.md3_ss15.exception.ResourceNotFoundException;
import com.learn.project.md3_ss15.model.dto.CreateReviewDTO;
import com.learn.project.md3_ss15.model.entity.OrderStatus;
import com.learn.project.md3_ss15.model.entity.Product;
import com.learn.project.md3_ss15.model.entity.Review;
import com.learn.project.md3_ss15.model.entity.User;
import com.learn.project.md3_ss15.model.response.ApiResponse;
import com.learn.project.md3_ss15.model.response.ReviewResponse;
import com.learn.project.md3_ss15.repository.OrderRepository;
import com.learn.project.md3_ss15.repository.ProductRepository;
import com.learn.project.md3_ss15.repository.ReviewRepository;
import com.learn.project.md3_ss15.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReviewServiceImpl implements IReviewService {
    private final ReviewRepository reviewRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public ApiResponse<Review> addReview(CreateReviewDTO dto, String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        Product product = productRepository.findById(dto.getProductId()).orElseThrow();

        boolean hasPurchased = orderRepository.existsByUserAndStatusAndOrderItems_Product(
                user, OrderStatus.SUCCESS, product);

        if (!hasPurchased) {
            throw new BaseCustomException("Bạn chỉ có thể đánh giá sản phẩm sau khi đã mua hàng thành công", HttpStatus.FORBIDDEN);
        }

        Review review = modelMapper.map(dto, Review.class);

        return new ApiResponse<>(201, "Cảm ơn bạn đã đánh giá!", reviewRepository.save(review));
    }

    @Override
    public ApiResponse<List<ReviewResponse>> findByProductId(Long productId) {
        log.info("Khách hàng đang xem đánh giá cho sản phẩm ID: {}", productId);

        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Sản phẩm không tồn tại với ID: " + productId);
        }

        List<Review> reviews = reviewRepository.findAllByProductIdOrderByCreatedDateDesc(productId);

        List<ReviewResponse> responseDTOs = reviews.stream()
                .map(review -> {
                    ReviewResponse dto = modelMapper.map(review, ReviewResponse.class);
                    // Ghi đè tên hiển thị từ User Entity
                    dto.setUserName(review.getUser().getEmail());
                    return dto;
                })
                .toList();

        return new ApiResponse<>(200, "Lấy danh sách đánh giá thành công", responseDTOs);
    }
}
