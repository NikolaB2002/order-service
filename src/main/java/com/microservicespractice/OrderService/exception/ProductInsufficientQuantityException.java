package com.microservicespractice.OrderService.exception;

public class ProductInsufficientQuantityException extends RuntimeException {
    public ProductInsufficientQuantityException(String message) {
        super(message);
    }
}
