package com.microservicespractice.OrderService.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ApplicationError {
    private LocalDateTime timestamp;
    private String message;
    private String errorCode;
}
