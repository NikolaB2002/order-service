package com.microservicespractice.OrderService.model;

import com.microservicespractice.OrderService.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {
    private long productId;
    private long totalAmount;
    private long orderQuantity;
    private PaymentMethod paymentMethod;
}
