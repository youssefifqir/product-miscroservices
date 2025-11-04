package com.youssef.productcompositeservice.exception;

public class ProductCompositeException extends RuntimeException {
    public ProductCompositeException(String message) {
        super(message);
    }

    public ProductCompositeException(String message, Throwable cause) {
        super(message, cause);
    }
}