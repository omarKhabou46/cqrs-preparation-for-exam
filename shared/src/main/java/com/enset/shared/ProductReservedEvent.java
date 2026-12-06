package com.enset.shared;

public record ProductReservedEvent(String productId, String orderId, long quantity, double unitPrice, double discount) {
}
