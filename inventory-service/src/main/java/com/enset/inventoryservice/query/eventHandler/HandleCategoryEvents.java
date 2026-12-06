package com.enset.inventoryservice.query.eventHandler;

import com.enset.inventoryservice.events.CreateCategoryEvent;
import com.enset.inventoryservice.query.dao.CategoryRepo;
import com.enset.inventoryservice.query.entite.Category;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class HandleCategoryEvents {

    private final CategoryRepo categoryRepo;

    @EventHandler
    public void handleCreateCategoryEvent(CreateCategoryEvent createCategoryEvent) {
        Category category = Category.builder()
                .id(createCategoryEvent.id())
                .name(createCategoryEvent.name())
                .desc(createCategoryEvent.desc())
                .build();

        categoryRepo.save(category);
    }



}
