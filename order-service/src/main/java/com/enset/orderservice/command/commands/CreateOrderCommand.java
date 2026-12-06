package com.enset.orderservice.command.commands;

import com.enset.shared.ItemsDTO;
import com.enset.shared.enumiration.OrderStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;
import java.util.Set;

public record CreateOrderCommand(@TargetAggregateIdentifier String id, String clientId, OrderStatus orderStatus, String addressDelivery, LocalDateTime deleveryDate, LocalDateTime orderDate,
                                 Set<ItemsDTO> itemsDTOS) {
}
