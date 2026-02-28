package com.microservicespractice.OrderService.service.impl;

import com.microservicespractice.OrderService.dto.OrderDTO;
import com.microservicespractice.OrderService.external.ProductService;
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
    private final OrderRepository orderRepository;
    private final ProductService productService;

    @Override
    public OrderDTO placeOrder(OrderDTO orderDTO) {
        orderDTO.setOrderStatus("CREATED");
        orderDTO.setOrderDate(Instant.now());
        productService.reduceProductQuantity(orderDTO.getProductId(), orderDTO.getOrderQuantity());
        return MAPPER.mapOrderToOrderDTO(orderRepository.save(MAPPER.mapOrderDTOToOrder(orderDTO)));
    }
}
