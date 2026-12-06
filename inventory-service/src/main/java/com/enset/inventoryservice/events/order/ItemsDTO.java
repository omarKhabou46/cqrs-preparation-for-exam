package com.enset.inventoryservice.events.order;

public record ItemsDTO(String productId, double unitPrice, long quantity, double discount) {
}
