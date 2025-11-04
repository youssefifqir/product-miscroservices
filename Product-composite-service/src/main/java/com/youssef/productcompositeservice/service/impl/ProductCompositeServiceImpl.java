package com.youssef.productcompositeservice.service.impl;

import com.youssef.productcompositeservice.client.CircuitProductFeignClient;
import com.youssef.productcompositeservice.client.CircuitRecommendationFeignClient;
import com.youssef.productcompositeservice.client.CircuitReviewFeignClient;
import com.youssef.productcompositeservice.controller.dto.ProductDto;
import com.youssef.productcompositeservice.controller.dto.RecommendationDto;
import com.youssef.productcompositeservice.controller.dto.ReviewDto;
import com.youssef.productcompositeservice.controller.dto.response.ProductCompositeResponseDto;
import com.youssef.productcompositeservice.service.facade.ProductCompositeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductCompositeServiceImpl implements ProductCompositeService {

    private final CircuitProductFeignClient productClient;
    private final CircuitReviewFeignClient reviewClient;
    private final CircuitRecommendationFeignClient recommendationClient;

    @Override
    public ProductCompositeResponseDto getProductComposite(Long productId) {
        log.info("Fetching composite data for product ID={}", productId);

        // Fetch product info
        ProductDto product = productClient.getProductById(productId);
        log.info("Fetched product: {}", product.getName());

        // Fetch reviews
        List<ReviewDto> reviews = reviewClient.getReviewsByProductId(productId);
        log.info("Fetched {} reviews for product ID={}", reviews.size(), productId);

        // Fetch recommendations
        List<RecommendationDto> recommendations = recommendationClient.getRecommendationsByProductId(productId);
        log.info("Fetched {} recommendations for product ID={}", recommendations.size(), productId);

        // Aggregate and return
        ProductCompositeResponseDto composite = new ProductCompositeResponseDto();
        composite.setProduct(product);
        composite.setReviews(reviews);
        composite.setRecommendations(recommendations);

        log.info("Successfully aggregated composite data for product ID={}", productId);
        return composite;
    }
}