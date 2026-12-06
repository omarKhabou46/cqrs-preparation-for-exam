package com.enset.orderservice.query.dtos;

import java.util.List;

public record OrdersDTOResponse(List<OrderResponseDTO> orders) {
}
