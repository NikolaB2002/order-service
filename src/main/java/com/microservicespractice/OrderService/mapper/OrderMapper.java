package com.microservicespractice.OrderService.mapper;

import com.microservicespractice.OrderService.dto.OrderDTO;
import com.microservicespractice.OrderService.entity.Order;
import com.microservicespractice.OrderService.model.OrderRequest;
import com.microservicespractice.OrderService.model.OrderResponse;
import org.mapstruct.Mapper;

@Mapper
public interface OrderMapper {
    OrderDTO mapOrderToOrderDTO(Order order);

    Order mapOrderDTOToOrder(OrderDTO orderDTO);

    OrderDTO mapOrderRequestToOrderDTO(OrderRequest orderRequest);

    OrderResponse mapOrderDTOToOrderResponse(OrderDTO orderDTO);
}
