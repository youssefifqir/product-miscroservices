package com.youssef.productcompositeservice.client;

import com.youssef.productcompositeservice.controller.dto.ProductDto;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CircuitProductFeignClient {

    private final ProductFeignClient productFeignClient;
    private static int count = 0;

    public CircuitProductFeignClient(ProductFeignClient productFeignClient) {
        this.productFeignClient = productFeignClient;
    }

    @CircuitBreaker(name = "productService", fallbackMethod = "getDummyProduct")
    public ProductDto getProductById(Long productId) {
        count++;
        log.info("Count of calls to product-service: {}", count);
        return productFeignClient.getProductById(productId);
    }

    public ProductDto getDummyProduct(Long productId, Throwable throwable) {
        log.error("Error calling product-service: {}", throwable.getMessage());
        ProductDto fallback = new ProductDto();
        fallback.setProductId(productId);
        fallback.setName("Product Service Unavailable (Fallback)");
        fallback.setWeight(0);
        return fallback;
    }
}