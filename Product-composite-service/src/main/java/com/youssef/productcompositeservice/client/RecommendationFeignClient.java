package com.youssef.productcompositeservice.client;

import com.youssef.productcompositeservice.controller.dto.RecommendationDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "recommendation-service")
public interface RecommendationFeignClient {

    @GetMapping("/api/v1/recommendations/product/{productId}")
    List<RecommendationDto> getRecommendationsByProductId(@PathVariable("productId") Long productId);
}