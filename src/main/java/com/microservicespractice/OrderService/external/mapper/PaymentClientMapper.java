package com.microservicespractice.OrderService.external.mapper;

import com.microservicespractice.OrderService.dto.OrderDTO;
import com.microservicespractice.OrderService.external.request.PaymentRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface PaymentClientMapper {
    @Mapping(source = "totalAmount", target = "amount")
    PaymentRequest mapOrderDtoToPaymentRequest(OrderDTO orderDTO);
}
