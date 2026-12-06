package com.enset.inventoryservice.command.dto;

import com.enset.inventoryservice.enumeration.ProductStatus;

public record ProduitDTO(String name, double price, long quantity, ProductStatus status, String categoryId, double discount) {
}
