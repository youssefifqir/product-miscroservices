package com.youssef.productcompositeservice.client;

import com.youssef.productcompositeservice.controller.dto.ReviewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "review-service")
//@FeignClient(name = "review-service-local", url = "http://localhost:8086")
public interface ReviewFeignClient {

    @GetMapping("/api/v1/reviews/product/{productId}")
    List<ReviewDto> getReviewsByProductId(@PathVariable("productId") Long productId);
}