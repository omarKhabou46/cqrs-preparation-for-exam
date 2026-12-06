package com.enset.orderservice.events;

public record ProductReservedEvent(String productId, String orderId, long quantity, double unitPrice, double discount) {
}
