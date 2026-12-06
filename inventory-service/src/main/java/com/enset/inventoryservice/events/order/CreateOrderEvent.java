package com.enset.inventoryservice.events.order;

import com.enset.inventoryservice.query.dtos.order.ItemsDTO;

import java.time.LocalDateTime;
import java.util.Set;


public record CreateOrderEvent(String id, String clientId, String addressDelivery, LocalDateTime deleveryDate, LocalDateTime orderDate,
                               Set<ItemsDTO> itemsDTOS) {
}
