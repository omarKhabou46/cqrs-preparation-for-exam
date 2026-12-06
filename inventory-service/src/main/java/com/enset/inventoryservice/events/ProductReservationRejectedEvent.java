package com.enset.inventoryservice.events;

public record ProductReservationRejectedEvent(String productId, String orderId, String cause) {
}
