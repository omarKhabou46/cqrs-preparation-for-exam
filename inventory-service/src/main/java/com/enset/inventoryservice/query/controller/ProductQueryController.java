package com.enset.inventoryservice.query.controller;

import com.enset.inventoryservice.query.dtos.CategoryResponseDTO;
import com.enset.inventoryservice.query.dtos.ProductResponseDTO;
import com.enset.inventoryservice.query.queries.GetAllCategoryQuery;
import com.enset.inventoryservice.query.queries.GetAllProducts;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/inventory-service/products/query")
@RequiredArgsConstructor
public class ProductQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<ProductResponseDTO> getAllCategories() {
        CompletableFuture<ProductResponseDTO> query = queryGateway.query(new GetAllProducts(), ProductResponseDTO.class);
        return query;
    }

}
