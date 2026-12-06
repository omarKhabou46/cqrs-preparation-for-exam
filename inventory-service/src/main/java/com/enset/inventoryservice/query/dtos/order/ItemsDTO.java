package com.enset.inventoryservice.query.dtos.order;

public record ItemsDTO(String productId, double unitPrice, long quantity, double discount, String orderId) {
}
