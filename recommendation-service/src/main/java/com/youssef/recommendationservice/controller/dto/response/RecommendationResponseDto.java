package com.youssef.recommendationservice.controller.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecommendationResponseDto {
    private Long recommendationId;
    private Long productId;
    private String author;
    private Integer rate;
    private String content;
}