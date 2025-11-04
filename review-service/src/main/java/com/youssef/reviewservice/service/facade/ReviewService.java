package com.youssef.reviewservice.service.facade;

import com.youssef.reviewservice.domain.Review;

import java.util.List;

public interface ReviewService {
    Review create(Review review);
    Review getById(Long reviewId);
    List<Review> getAll();
    List<Review> getByProductId(Long productId);
    Review update(Long reviewId, Review review);
    void delete(Long reviewId);
}