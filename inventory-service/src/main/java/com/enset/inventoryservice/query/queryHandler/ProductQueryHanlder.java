package com.enset.inventoryservice.query.queryHandler;

import com.enset.inventoryservice.query.dao.CategoryRepo;
import com.enset.inventoryservice.query.dao.ProductRepo;
import com.enset.inventoryservice.query.dtos.CategoryResponseDTO;
import com.enset.inventoryservice.query.dtos.ProductResponseDTO;
import com.enset.inventoryservice.query.queries.GetAllCategoryQuery;
import com.enset.inventoryservice.query.queries.GetAllProducts;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductQueryHanlder {

    private final ProductRepo productRepo;

    @QueryHandler
    public ProductResponseDTO getAllProducts(GetAllProducts getAllProducts) {
        return new ProductResponseDTO(productRepo.findAll());
    }
}
