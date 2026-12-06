package com.enset.inventoryservice.query.dtos;

import com.enset.inventoryservice.query.entite.Category;

import java.util.List;

public record CategoryResponseDTO(List<Category> categories) {
}
