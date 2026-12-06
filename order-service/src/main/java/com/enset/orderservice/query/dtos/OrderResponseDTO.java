package com.enset.orderservice.query.dtos;

import com.enset.orderservice.enumiration.OrderStatus;
import java.time.LocalDateTime;
import java.util.Set;

public record OrderResponseDTO(
        String id,
        String clientId,
        LocalDateTime orderDate,
        LocalDateTime deliveryDate,
        String addressDelivery,
        OrderStatus statut,
        Set<ItemDTOResponse> itemsSet
) {
}