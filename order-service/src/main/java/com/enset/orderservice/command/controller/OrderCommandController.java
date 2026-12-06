package com.enset.orderservice.command.controller;

import com.enset.orderservice.command.dto.OrderDTO;
import com.enset.orderservice.command.commands.CreateOrderCommand;
import com.enset.shared.enumiration.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/order-service/command/order")
@RequiredArgsConstructor
public class OrderCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<String> createOrder(@RequestBody OrderDTO orderDTO) {
        CompletableFuture<String> res = commandGateway.send(new CreateOrderCommand(
                UUID.randomUUID().toString(),
                orderDTO.clientId(),
                OrderStatus.CREATED,
                orderDTO.addressDelivery(),
                orderDTO.deliveryDate(),
                LocalDateTime.now(),
                orderDTO.itemsDTOSet()
        ));
        return res;
    }

}
