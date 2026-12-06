package com.enset.orderservice.query.dtos;

public record ItemDTOResponse(String productId, double unitPrice, long quantity, double discount) {
}
