package com.youssef.productcompositeservice.controller.ws;

import com.youssef.productcompositeservice.controller.dto.response.ProductCompositeResponseDto;
import com.youssef.productcompositeservice.service.facade.ProductCompositeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/product-composite")
@RequiredArgsConstructor
@Slf4j
public class ProductCompositeWs {

    private final ProductCompositeService productCompositeService;

    @GetMapping("/{productId}")
    public ResponseEntity<ProductCompositeResponseDto> getProductComposite(@PathVariable Long productId) {
        log.info("Received request for composite product ID={} from port={}",
                productId, System.getProperty("server.port", "unknown"));

        ProductCompositeResponseDto composite = productCompositeService.getProductComposite(productId);

        return ResponseEntity.ok(composite);
    }
}