package com.youssef.productservice.controller.converter;

import com.youssef.productservice.controller.dto.request.ProductRequestDto;
import com.youssef.productservice.controller.dto.response.ProductResponseDto;
import com.youssef.productservice.domain.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductConverter {

    public Product toEntity(ProductRequestDto dto) {
        if (dto == null) return null;

        Product product = new Product();
        product.setName(dto.getName());
        product.setWeight(dto.getWeight());
        return product;
    }

    public ProductResponseDto toResponseDto(Product entity) {
        if (entity == null) return null;

        ProductResponseDto dto = new ProductResponseDto();
        dto.setProductId(entity.getProductId());
        dto.setName(entity.getName());
        dto.setWeight(entity.getWeight());
        return dto;
    }
}