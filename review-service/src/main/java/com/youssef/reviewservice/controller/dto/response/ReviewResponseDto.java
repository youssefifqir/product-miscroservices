package com.youssef.reviewservice.controller.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReviewResponseDto {
    private Long reviewId;
    private Long productId;
    private String author;
    private String subject;
    private String content;
}