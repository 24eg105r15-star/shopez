package com.shopez.service;

import com.shopez.dto.ReviewDTO;
import com.shopez.model.Review;
import com.shopez.repository.ReviewRepository;
import com.shopez.repository.ProductRepository;
import com.shopez.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    public ReviewDTO createReview(ReviewDTO reviewDTO, Long userId) {
        Review review = Review.builder()
                .product(productRepository.findById(reviewDTO.getProductId())
                        .orElseThrow(() -> new RuntimeException("Product not found")))
                .user(userRepository.findById(userId)
                        .orElseThrow(() -> new RuntimeException("User not found")))
                .rating(reviewDTO.getRating())
                .comment(reviewDTO.getComment())
                .verified(true)
                .build();

        Review saved = reviewRepository.save(review);
        return modelMapper.map(saved, ReviewDTO.class);
    }

    public Page<ReviewDTO> getProductReviews(Long productId, Pageable pageable) {
        return reviewRepository.findByProduct_Id(productId, pageable)
                .map(review -> modelMapper.map(review, ReviewDTO.class));
    }

    public ReviewDTO updateReview(Long id, ReviewDTO reviewDTO) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        
        if (reviewDTO.getRating() != null) review.setRating(reviewDTO.getRating());
        if (reviewDTO.getComment() != null) review.setComment(reviewDTO.getComment());

        Review updated = reviewRepository.save(review);
        return modelMapper.map(updated, ReviewDTO.class);
    }

    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }
}
