package com.enset.shared;

public record ProductReservationRejectedEvent(String productId, String orderId, String cause) {
}
