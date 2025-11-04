package com.youssef.recommendationservice.service.impl;

import com.youssef.recommendationservice.domain.Recommendation;
import com.youssef.recommendationservice.exception.RecommendationNotFoundException;
import com.youssef.recommendationservice.repository.RecommendationRepository;
import com.youssef.recommendationservice.service.facade.RecommendationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RecommendationServiceImpl implements RecommendationService {

    private final RecommendationRepository repository;

    @Override
    public Recommendation create(Recommendation recommendation) {
        Recommendation saved = repository.save(recommendation);
        log.info("Created recommendation with ID={} for product ID={}", saved.getRecommendationId(), saved.getProductId());
        return saved;
    }

    @Override
    public Recommendation getById(Long recommendationId) {
        log.info("Fetching recommendation with ID={}", recommendationId);
        return repository.findById(recommendationId)
                .orElseThrow(() -> new RecommendationNotFoundException("Recommendation not found with id " + recommendationId));
    }

    @Override
    public List<Recommendation> getAll() {
        log.info("Fetching all recommendations");
        return repository.findAll();
    }

    @Override
    public List<Recommendation> getByProductId(Long productId) {
        log.info("Fetching recommendations for product ID={}", productId);
        return repository.findByProductId(productId);
    }

    @Override
    public Recommendation update(Long recommendationId, Recommendation updated) {
        log.info("Updating recommendation with ID={}", recommendationId);
        Recommendation existing = getById(recommendationId);
        existing.setProductId(updated.getProductId());
        existing.setAuthor(updated.getAuthor());
        existing.setRate(updated.getRate());
        existing.setContent(updated.getContent());
        return repository.save(existing);
    }

    @Override
    public void delete(Long recommendationId) {
        log.info("Deleting recommendation with ID={}", recommendationId);
        if (!repository.existsById(recommendationId)) {
            throw new RecommendationNotFoundException("Recommendation not found with id " + recommendationId);
        }
        repository.deleteById(recommendationId);
    }
}