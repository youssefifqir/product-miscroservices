package com.youssef.recommendationservice.controller.converter;

import com.youssef.recommendationservice.controller.dto.request.RecommendationRequestDto;
import com.youssef.recommendationservice.controller.dto.response.RecommendationResponseDto;
import com.youssef.recommendationservice.domain.Recommendation;
import org.springframework.stereotype.Component;

@Component
public class RecommendationConverter {

    public Recommendation toEntity(RecommendationRequestDto dto) {
        if (dto == null) return null;

        Recommendation recommendation = new Recommendation();
        recommendation.setProductId(dto.getProductId());
        recommendation.setAuthor(dto.getAuthor());
        recommendation.setRate(dto.getRate());
        recommendation.setContent(dto.getContent());
        return recommendation;
    }

    public RecommendationResponseDto toResponseDto(Recommendation entity) {
        if (entity == null) return null;

        RecommendationResponseDto dto = new RecommendationResponseDto();
        dto.setRecommendationId(entity.getRecommendationId());
        dto.setProductId(entity.getProductId());
        dto.setAuthor(entity.getAuthor());
        dto.setRate(entity.getRate());
        dto.setContent(entity.getContent());
        return dto;
    }
}