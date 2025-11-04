package com.youssef.reviewservice.service.impl;

import com.youssef.reviewservice.domain.Review;
import com.youssef.reviewservice.exception.ReviewNotFoundException;
import com.youssef.reviewservice.repository.ReviewRepository;
import com.youssef.reviewservice.service.facade.ReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository repository;

    @Override
    public Review create(Review review) {
        Review saved = repository.save(review);
        log.info("Created review with ID={} for product ID={}", saved.getReviewId(), saved.getProductId());
        return saved;
    }

    @Override
    public Review getById(Long reviewId) {
        log.info("Fetching review with ID={}", reviewId);
        return repository.findById(reviewId)
                .orElseThrow(() -> new ReviewNotFoundException("Review not found with id " + reviewId));
    }

    @Override
    public List<Review> getAll() {
        log.info("Fetching all reviews");
        return repository.findAll();
    }

    @Override
    public List<Review> getByProductId(Long productId) {
        log.info("Fetching reviews for product ID={}", productId);
        return repository.findByProductId(productId);
    }

    @Override
    public Review update(Long reviewId, Review updated) {
        log.info("Updating review with ID={}", reviewId);
        Review existing = getById(reviewId);
        existing.setProductId(updated.getProductId());
        existing.setAuthor(updated.getAuthor());
        existing.setSubject(updated.getSubject());
        existing.setContent(updated.getContent());
        return repository.save(existing);
    }

    @Override
    public void delete(Long reviewId) {
        log.info("Deleting review with ID={}", reviewId);
        if (!repository.existsById(reviewId)) {
            throw new ReviewNotFoundException("Review not found with id " + reviewId);
        }
        repository.deleteById(reviewId);
    }
}