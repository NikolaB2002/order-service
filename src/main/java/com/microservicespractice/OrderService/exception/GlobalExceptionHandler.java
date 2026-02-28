package com.microservicespractice.OrderService.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ProductInsufficientQuantityException.class)
    public ResponseEntity<ApplicationError> handleProductInsufficientQuantityException(ProductInsufficientQuantityException ex) {
        ApplicationError error = new ApplicationError(
                LocalDateTime.now(),
                "Product does not have sufficient quantity!!!",
                "PRODUCT_INSUFFICIENT_QUANTITY"
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
