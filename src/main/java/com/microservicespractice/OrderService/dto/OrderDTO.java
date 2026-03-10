package com.microservicespractice.OrderService.dto;

import com.microservicespractice.OrderService.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {
    private Long orderId;
    private Long productId;
    private Long orderQuantity;
    private Instant orderDate;
    private String orderStatus;
    private Long totalAmount;
    private PaymentMethod paymentMethod;
}
