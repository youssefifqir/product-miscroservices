package com.youssef.recommendationservice.controller.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecommendationRequestDto {

    @NotNull(message = "Product ID is required")
    private Long productId;

    @NotBlank(message = "Author is required")
    private String author;

    @NotNull(message = "Rate cannot be null")
    @Min(value = 0, message = "Rate must be between 0 and 100")
    @Max(value = 100, message = "Rate must be between 0 and 100")
    private Integer rate;

    @NotBlank(message = "Content is required")
    private String content;
}