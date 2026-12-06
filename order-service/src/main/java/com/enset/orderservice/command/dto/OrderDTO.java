package com.enset.orderservice.command.dto;
import java.time.LocalDateTime;
import java.util.Set;

public record OrderDTO(String clientId, LocalDateTime deliveryDate, String addressDelivery, Set<ItemsDTO> itemsDTOSet) {
}
