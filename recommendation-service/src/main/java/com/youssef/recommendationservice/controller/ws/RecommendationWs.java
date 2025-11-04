package com.youssef.recommendationservice.controller.ws;

import com.youssef.recommendationservice.controller.converter.RecommendationConverter;
import com.youssef.recommendationservice.controller.dto.request.RecommendationRequestDto;
import com.youssef.recommendationservice.controller.dto.response.RecommendationResponseDto;
import com.youssef.recommendationservice.domain.Recommendation;
import com.youssef.recommendationservice.service.facade.RecommendationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/recommendations")
@RequiredArgsConstructor
@Slf4j
public class RecommendationWs {

    private final RecommendationService recommendationService;
    private final RecommendationConverter converter;

    @PostMapping
    public ResponseEntity<RecommendationResponseDto> create(@Valid @RequestBody RecommendationRequestDto requestDto) {
        Recommendation recommendation = converter.toEntity(requestDto);
        Recommendation saved = recommendationService.create(recommendation);
        return ResponseEntity.ok(converter.toResponseDto(saved));
    }

    @GetMapping("/{recommendationId}")
    public ResponseEntity<RecommendationResponseDto> getById(@PathVariable Long recommendationId) {
        Recommendation recommendation = recommendationService.getById(recommendationId);
        log.info("Serving recommendation id={} from port={}", recommendationId, System.getProperty("server.port", "unknown"));
        return ResponseEntity.ok(converter.toResponseDto(recommendation));
    }

    @GetMapping
    public ResponseEntity<List<RecommendationResponseDto>> getAll() {
        List<RecommendationResponseDto> list = recommendationService.getAll()
                .stream()
                .map(converter::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<RecommendationResponseDto>> getByProductId(@PathVariable Long productId) {
        List<RecommendationResponseDto> list = recommendationService.getByProductId(productId)
                .stream()
                .map(converter::toResponseDto)
                .collect(Collectors.toList());
        log.info("Serving {} recommendations for product ID={}", list.size(), productId);
        return ResponseEntity.ok(list);
    }

    @PutMapping("/{recommendationId}")
    public ResponseEntity<RecommendationResponseDto> update(
            @PathVariable Long recommendationId,
            @Valid @RequestBody RecommendationRequestDto dto) {
        Recommendation recommendation = converter.toEntity(dto);
        Recommendation updated = recommendationService.update(recommendationId, recommendation);
        return ResponseEntity.ok(converter.toResponseDto(updated));
    }

    @DeleteMapping("/{recommendationId}")
    public ResponseEntity<Void> delete(@PathVariable Long recommendationId) {
        recommendationService.delete(recommendationId);
        return ResponseEntity.noContent().build();
    }
}