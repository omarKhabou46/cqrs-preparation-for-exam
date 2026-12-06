package com.enset.inventoryservice.query.dtos;

import com.enset.inventoryservice.query.entite.Product;

import java.util.List;

public record ProductResponseDTO(List<Product> products) {
}
