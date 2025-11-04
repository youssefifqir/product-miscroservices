package com.youssef.productcompositeservice.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationDto {
    private Long recommendationId;
    private Long productId;
    private String author;
    private Integer rate;
    private String content;
}