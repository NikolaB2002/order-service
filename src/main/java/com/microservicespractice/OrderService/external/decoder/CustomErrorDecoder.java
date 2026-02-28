package com.microservicespractice.OrderService.external.decoder;

import com.microservicespractice.OrderService.exception.ProductInsufficientQuantityException;
import com.microservicespractice.OrderService.external.response.ErrorResponse;
import feign.Response;
import feign.codec.ErrorDecoder;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

public class CustomErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String s, Response response) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            ErrorResponse errorResponse = objectMapper.readValue(response.body().asInputStream(), ErrorResponse.class);

            return new ProductInsufficientQuantityException(errorResponse.getErrorMessage());
        } catch (IOException e) {
            throw new ProductInsufficientQuantityException(e.getMessage());
        }
    }
}
