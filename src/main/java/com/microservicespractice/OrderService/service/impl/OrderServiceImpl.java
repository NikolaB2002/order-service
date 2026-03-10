package com.microservicespractice.OrderService.service.impl;

import com.microservicespractice.OrderService.dto.OrderDTO;
import com.microservicespractice.OrderService.external.client.PaymentClient;
import com.microservicespractice.OrderService.external.client.ProductClient;
import com.microservicespractice.OrderService.external.mapper.PaymentClientMapper;
import com.microservicespractice.OrderService.mapper.OrderMapper;
import com.microservicespractice.OrderService.repository.OrderRepository;
import com.microservicespractice.OrderService.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private static final OrderMapper MAPPER = Mappers.getMapper((OrderMapper.class));
    private static final PaymentClientMapper PAYMENT_MAPPER = Mappers.getMapper((PaymentClientMapper.class));
    private final OrderRepository orderRepository;
    private final ProductClient productClient;
    private final PaymentClient paymentClient;

    @Override
    public OrderDTO placeOrder(OrderDTO orderDTO) {
        orderDTO.setOrderStatus("CREATED");
        orderDTO.setOrderDate(Instant.now());
        productClient.reduceProductQuantity(orderDTO.getProductId(), orderDTO.getOrderQuantity());
        OrderDTO savedOrderDTOP = MAPPER.mapOrderToOrderDTO(orderRepository.save(MAPPER.mapOrderDTOToOrder(orderDTO)));
        savedOrderDTOP.setPaymentMethod(orderDTO.getPaymentMethod());
        try{
            paymentClient.processPayment(PAYMENT_MAPPER.mapOrderDtoToPaymentRequest(savedOrderDTOP));
            savedOrderDTOP.setOrderStatus("PLACED");
        }catch (Exception e){
            savedOrderDTOP.setOrderStatus("PAYMENT_FAILED");
        }
        return MAPPER.mapOrderToOrderDTO(orderRepository.save(MAPPER.mapOrderDTOToOrder(savedOrderDTOP)));
    }
}
