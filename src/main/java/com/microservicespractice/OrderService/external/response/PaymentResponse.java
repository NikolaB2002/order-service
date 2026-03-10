package com.microservicespractice.OrderService.external.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponse {
    private long id;
    private long orderId;
    private String paymentMethod;
    private String referenceNumber;
    private Instant paymentDate;
    private String paymentStatus;
    private long totalAmount;
}
