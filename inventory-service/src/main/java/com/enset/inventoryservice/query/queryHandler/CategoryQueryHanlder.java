package com.enset.inventoryservice.query.queryHandler;

import com.enset.inventoryservice.query.dao.CategoryRepo;
import com.enset.inventoryservice.query.dtos.CategoryResponseDTO;
import com.enset.inventoryservice.query.queries.GetAllCategoryQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CategoryQueryHanlder {

    private final CategoryRepo categoryRepo;

    @QueryHandler
    public CategoryResponseDTO getAllcategories(GetAllCategoryQuery getAllCategoryQuery) {
        return new CategoryResponseDTO(categoryRepo.findAll());
    }
}
