package com.youssef.recommendationservice.exception;

public class RecommendationValidationException extends RuntimeException {
    public RecommendationValidationException(String message) {
        super(message);
    }
}