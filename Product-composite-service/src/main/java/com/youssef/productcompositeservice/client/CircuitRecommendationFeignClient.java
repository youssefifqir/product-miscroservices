package com.youssef.productcompositeservice.client;

import com.youssef.productcompositeservice.controller.dto.RecommendationDto;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class CircuitRecommendationFeignClient {

    private final RecommendationFeignClient recommendationFeignClient;
    private static int count = 0;

    public CircuitRecommendationFeignClient(RecommendationFeignClient recommendationFeignClient) {
        this.recommendationFeignClient = recommendationFeignClient;
    }

    @CircuitBreaker(name = "recommendationService", fallbackMethod = "getDummyRecommendations")
    public List<RecommendationDto> getRecommendationsByProductId(Long productId) {
        count++;
        log.info("Count of calls to recommendation-service: {}", count);
        return recommendationFeignClient.getRecommendationsByProductId(productId);
    }

    public List<RecommendationDto> getDummyRecommendations(Long productId, Throwable throwable) {
        log.error("Error calling recommendation-service: {}", throwable.getMessage());
        RecommendationDto fallback = new RecommendationDto();
        fallback.setRecommendationId(0L);
        fallback.setProductId(productId);
        fallback.setAuthor("Fallback");
        fallback.setRate(0);
        fallback.setContent("Recommendations are temporarily unavailable");

        List<RecommendationDto> fallbackList = new ArrayList<>();
        fallbackList.add(fallback);
        return fallbackList;
    }
}