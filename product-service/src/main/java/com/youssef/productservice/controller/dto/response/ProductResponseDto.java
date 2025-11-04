package com.youssef.productservice.controller.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponseDto {
    private Long productId;
    private String name;
    private Double weight;
}