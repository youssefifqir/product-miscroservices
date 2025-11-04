package com.youssef.productservice.service.impl;

import com.youssef.productservice.domain.Product;
import com.youssef.productservice.exception.ProductNotFoundException;
import com.youssef.productservice.repository.ProductRepository;
import com.youssef.productservice.service.facade.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public Product create(Product product) {
        Product saved = repository.save(product);
        log.info("Created product with ID={}", saved.getProductId());
        return saved;
    }

    @Override
    public Product getById(Long productId) {
        log.info("Fetching product with ID={}", productId);
        return repository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id " + productId));
    }

    @Override
    public List<Product> getAll() {
        log.info("Fetching all products");
        return repository.findAll();
    }

    @Override
    public Product update(Long productId, Product updated) {
        log.info("Updating product with ID={}", productId);
        Product existing = getById(productId);
        existing.setName(updated.getName());
        existing.setWeight(updated.getWeight());
        return repository.save(existing);
    }

    @Override
    public void delete(Long productId) {
        log.info("Deleting product with ID={}", productId);
        if (!repository.existsById(productId)) {
            throw new ProductNotFoundException("Product not found with id " + productId);
        }
        repository.deleteById(productId);
    }
}