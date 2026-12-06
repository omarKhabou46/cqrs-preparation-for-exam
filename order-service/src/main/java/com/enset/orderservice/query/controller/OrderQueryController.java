package com.enset.orderservice.query.controller;

import com.enset.orderservice.query.dtos.OrdersDTOResponse;
import com.enset.orderservice.query.queries.GetAllOrders;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/order-service/query/order")
@RequiredArgsConstructor
public class OrderQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<OrdersDTOResponse> getAllOrders() {
        CompletableFuture<OrdersDTOResponse> query = queryGateway.query(new GetAllOrders(), OrdersDTOResponse.class);
        return query;
    }

}
