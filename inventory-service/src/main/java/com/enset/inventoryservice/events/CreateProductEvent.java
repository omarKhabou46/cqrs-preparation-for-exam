package com.enset.inventoryservice.events;

import com.enset.inventoryservice.enumeration.ProductStatus;

public record CreateProductEvent(String id, String name, double price, long quantity, ProductStatus  productStatus, String categoryId, double discount) {
}
