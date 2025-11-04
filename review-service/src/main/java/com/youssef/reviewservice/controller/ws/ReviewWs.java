package com.youssef.reviewservice.controller.ws;

import com.youssef.reviewservice.controller.converter.ReviewConverter;
import com.youssef.reviewservice.controller.dto.request.ReviewRequestDto;
import com.youssef.reviewservice.controller.dto.response.ReviewResponseDto;
import com.youssef.reviewservice.domain.Review;
import com.youssef.reviewservice.service.facade.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/reviews")
@RequiredArgsConstructor
@Slf4j
public class ReviewWs {

    private final ReviewService reviewService;
    private final ReviewConverter converter;

    @PostMapping
    public ResponseEntity<ReviewResponseDto> create(@Valid @RequestBody ReviewRequestDto requestDto) {
        Review review = converter.toEntity(requestDto);
        Review saved = reviewService.create(review);
        return ResponseEntity.ok(converter.toResponseDto(saved));
    }

    @GetMapping("/{reviewId}")
    public ResponseEntity<ReviewResponseDto> getById(@PathVariable Long reviewId) {
        Review review = reviewService.getById(reviewId);
        log.info("Serving review id={} from port={}", reviewId, System.getProperty("server.port", "unknown"));
        return ResponseEntity.ok(converter.toResponseDto(review));
    }

    @GetMapping
    public ResponseEntity<List<ReviewResponseDto>> getAll() {
        List<ReviewResponseDto> list = reviewService.getAll()
                .stream()
                .map(converter::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<ReviewResponseDto>> getByProductId(@PathVariable Long productId) {
        List<ReviewResponseDto> list = reviewService.getByProductId(productId)
                .stream()
                .map(converter::toResponseDto)
                .collect(Collectors.toList());
        log.info("Serving {} reviews for product ID={}", list.size(), productId);
        return ResponseEntity.ok(list);
    }

    @PutMapping("/{reviewId}")
    public ResponseEntity<ReviewResponseDto> update(
            @PathVariable Long reviewId,
            @Valid @RequestBody ReviewRequestDto dto) {
        Review review = converter.toEntity(dto);
        Review updated = reviewService.update(reviewId, review);
        return ResponseEntity.ok(converter.toResponseDto(updated));
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<Void> delete(@PathVariable Long reviewId) {
        reviewService.delete(reviewId);
        return ResponseEntity.noContent().build();
    }
}