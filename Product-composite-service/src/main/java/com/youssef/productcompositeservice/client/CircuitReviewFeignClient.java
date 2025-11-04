package com.youssef.productcompositeservice.client;

import com.youssef.productcompositeservice.controller.dto.ReviewDto;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@Slf4j
public class CircuitReviewFeignClient {

    private final ReviewFeignClient reviewFeignClient;
    private static int count = 0;

    public CircuitReviewFeignClient(ReviewFeignClient reviewFeignClient) {
        this.reviewFeignClient = reviewFeignClient;
    }

    @CircuitBreaker(name = "reviewService", fallbackMethod = "getDummyReviews")
    public List<ReviewDto> getReviewsByProductId(Long productId) {
        count++;
        log.info("Count of calls to review-service: {}", count);
        return reviewFeignClient.getReviewsByProductId(productId);
    }

    // Only one fallback method
    public List<ReviewDto> getDummyReviews(Long productId, Throwable throwable) {
        log.error("FALLBACK TRIGGERED! Error calling review-service: {}", throwable.getMessage());
        return createFallbackReviews(productId);
    }

    private List<ReviewDto> createFallbackReviews(Long productId) {
        ReviewDto fallback = new ReviewDto();
        fallback.setReviewId(0L);
        fallback.setProductId(productId);
        fallback.setAuthor("Fallback");
        fallback.setSubject("Review Service Unavailable");
        fallback.setContent("Reviews are temporarily unavailable");

        List<ReviewDto> fallbackList = new ArrayList<>();
        fallbackList.add(fallback);
        return fallbackList;
    }
}

//@Service
//@Slf4j
//public class CircuitReviewFeignClient {
//
//    private final ReviewFeignClient reviewFeignClient;
//    private static int count = 0;
//
//    public CircuitReviewFeignClient(ReviewFeignClient reviewFeignClient) {
//        this.reviewFeignClient = reviewFeignClient;
//    }
//
//    @CircuitBreaker(name = "reviewService", fallbackMethod = "getDummyReviews")
//    public List<ReviewDto> getReviewsByProductId(Long productId) {
//        count++;
//        log.info("Count of calls to review-service: {}", count);
//        return reviewFeignClient.getReviewsByProductId(productId);
//    }
//
//    public List<ReviewDto> getDummyReviews(Long productId, Throwable throwable) {
//        log.error("Error calling review-service: {}", throwable.getMessage());
//        ReviewDto fallback = new ReviewDto();
//        fallback.setReviewId(0L);
//        fallback.setProductId(productId);
//        fallback.setAuthor("Fallback");
//        fallback.setSubject("Review Service Unavailable");
//        fallback.setContent("Reviews are temporarily unavailable");
//
//        List<ReviewDto> fallbackList = new ArrayList<>();
//        fallbackList.add(fallback);
//        return fallbackList;
//    }
//}