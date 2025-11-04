package com.youssef.productcompositeservice.service.facade;

import com.youssef.productcompositeservice.controller.dto.response.ProductCompositeResponseDto;

public interface ProductCompositeService {
    ProductCompositeResponseDto getProductComposite(Long productId);
}