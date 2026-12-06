package com.enset.inventoryservice.events.order;


import com.enset.inventoryservice.enumiration.OrderStatus;

import java.time.LocalDateTime;
import java.util.Set;

public record CreateOrderEvent(String id, String clientId, OrderStatus orderStatus, String addressDelivery, LocalDateTime deleveryDate,
                               LocalDateTime orderDate, Set<ItemsDTO> itemsDTOS) {
}
