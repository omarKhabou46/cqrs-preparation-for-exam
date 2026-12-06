package com.enset.orderservice.commands;

import com.enset.orderservice.command.dto.ItemsDTO;
import com.enset.orderservice.enumiration.OrderStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;
import java.util.Set;

public record CreateOrderCommand(@TargetAggregateIdentifier String id, String clientId, OrderStatus orderStatus, String addressDelivery, LocalDateTime deleveryDate, LocalDateTime orderDate,
                                 Set<ItemsDTO> itemsDTOS) {
}
