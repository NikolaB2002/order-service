package com.microservicespractice.OrderService.external.client;

import com.microservicespractice.OrderService.external.request.PaymentRequest;
import com.microservicespractice.OrderService.external.response.PaymentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "PAYMENT-SERVICE/payment")
public interface PaymentClient {
    @PostMapping
    ResponseEntity<PaymentResponse> processPayment(@RequestBody PaymentRequest paymentRequest);
}
