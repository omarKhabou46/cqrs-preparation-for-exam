package com.enset.inventoryservice.query.controller;

import com.enset.inventoryservice.query.dtos.CategoryResponseDTO;
import com.enset.inventoryservice.query.queries.GetAllCategoryQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/inventory-service/category/query")
@RequiredArgsConstructor
public class CategoryQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<CategoryResponseDTO> getAllCategories() {
        CompletableFuture<CategoryResponseDTO> query = queryGateway.query(new GetAllCategoryQuery(), CategoryResponseDTO.class);
        return query;
    }

}
