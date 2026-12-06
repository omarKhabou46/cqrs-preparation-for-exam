package com.enset.orderservice.command.dto;

public record ItemsDTO(String productId, double unitPrice, long quantity, double discount, String orderId) {
}
