package com.microservicespractice.OrderService.controller;

import com.microservicespractice.OrderService.mapper.OrderMapper;
import com.microservicespractice.OrderService.model.OrderRequest;
import com.microservicespractice.OrderService.model.OrderResponse;
import com.microservicespractice.OrderService.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.mapstruct.factory.Mappers;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    private static final OrderMapper MAPPER = Mappers.getMapper((OrderMapper.class));

    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest orderRequest){
        return new ResponseEntity<>(MAPPER.mapOrderDTOToOrderResponse(orderService.placeOrder(MAPPER.mapOrderRequestToOrderDTO(orderRequest))), HttpStatus.CREATED);
    }
}
