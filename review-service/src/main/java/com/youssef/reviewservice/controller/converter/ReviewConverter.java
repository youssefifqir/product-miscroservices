package com.youssef.reviewservice.controller.converter;

import com.youssef.reviewservice.controller.dto.request.ReviewRequestDto;
import com.youssef.reviewservice.controller.dto.response.ReviewResponseDto;
import com.youssef.reviewservice.domain.Review;
import org.springframework.stereotype.Component;

@Component
public class ReviewConverter {

    public Review toEntity(ReviewRequestDto dto) {
        if (dto == null) return null;

        Review review = new Review();
        review.setProductId(dto.getProductId());
        review.setAuthor(dto.getAuthor());
        review.setSubject(dto.getSubject());
        review.setContent(dto.getContent());
        return review;
    }

    public ReviewResponseDto toResponseDto(Review entity) {
        if (entity == null) return null;

        ReviewResponseDto dto = new ReviewResponseDto();
        dto.setReviewId(entity.getReviewId());
        dto.setProductId(entity.getProductId());
        dto.setAuthor(entity.getAuthor());
        dto.setSubject(entity.getSubject());
        dto.setContent(entity.getContent());
        return dto;
    }
}