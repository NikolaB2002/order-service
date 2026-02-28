package com.microservicespractice.OrderService.service;


import com.microservicespractice.OrderService.dto.OrderDTO;

public interface OrderService {

    OrderDTO placeOrder(OrderDTO orderDTO);

}
