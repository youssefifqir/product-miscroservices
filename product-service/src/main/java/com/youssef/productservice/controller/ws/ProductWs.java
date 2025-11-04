package com.youssef.productservice.controller.ws;

import com.youssef.productservice.controller.converter.ProductConverter;
import com.youssef.productservice.controller.dto.request.ProductRequestDto;
import com.youssef.productservice.controller.dto.response.ProductResponseDto;
import com.youssef.productservice.domain.Product;
import com.youssef.productservice.service.facade.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Slf4j
public class ProductWs {

    private final ProductService productService;
    private final ProductConverter converter;

    @PostMapping
    public ResponseEntity<ProductResponseDto> create(@Valid @RequestBody ProductRequestDto requestDto) {
        Product product = converter.toEntity(requestDto);
        Product saved = productService.create(product);
        return ResponseEntity.ok(converter.toResponseDto(saved));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> getById(@PathVariable Long productId) {
        Product product = productService.getById(productId);
        log.info("Serving product id={} from port={}", productId, System.getProperty("server.port", "unknown"));
        return ResponseEntity.ok(converter.toResponseDto(product));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAll() {
        List<ProductResponseDto> list = productService.getAll()
                .stream()
                .map(converter::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> update(
            @PathVariable Long productId,
            @Valid @RequestBody ProductRequestDto dto) {
        Product product = converter.toEntity(dto);
        Product updated = productService.update(productId, product);
        return ResponseEntity.ok(converter.toResponseDto(updated));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> delete(@PathVariable Long productId) {
        productService.delete(productId);
        return ResponseEntity.noContent().build();
    }
}