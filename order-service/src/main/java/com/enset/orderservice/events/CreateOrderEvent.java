package com.enset.orderservice.events;

import com.enset.orderservice.command.dto.ItemsDTO;
import com.enset.orderservice.enumiration.OrderStatus;

import java.time.LocalDateTime;
import java.util.Set;

public record CreateOrderEvent(String id, String clientId, OrderStatus orderStatus, String addressDelivery, LocalDateTime deleveryDate,
                               LocalDateTime orderDate, Set<ItemsDTO> itemsDTOS) {
}
