package com.youssef.recommendationservice.service.facade;

import com.youssef.recommendationservice.domain.Recommendation;

import java.util.List;

public interface RecommendationService {
    Recommendation create(Recommendation recommendation);
    Recommendation getById(Long recommendationId);
    List<Recommendation> getAll();
    List<Recommendation> getByProductId(Long productId);
    Recommendation update(Long recommendationId, Recommendation recommendation);
    void delete(Long recommendationId);
}