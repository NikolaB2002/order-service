package com.microservicespractice.OrderService.external.request;


import com.microservicespractice.OrderService.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequest {
    private long orderId;
    private Long amount;
    private String referenceNumber;
    private PaymentMethod paymentMethod;
}
