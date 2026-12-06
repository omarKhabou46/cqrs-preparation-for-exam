package com.enset.inventoryservice.query.eventHandler;

import com.enset.inventoryservice.events.CreateCategoryEvent;
import com.enset.inventoryservice.events.CreateProductEvent;
import com.enset.inventoryservice.events.ProductReservedEvent;
import com.enset.inventoryservice.query.dao.CategoryRepo;
import com.enset.inventoryservice.query.dao.ProductRepo;
import com.enset.inventoryservice.query.entite.Category;
import com.enset.inventoryservice.query.entite.Product;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class HandleProductEvents {

    private final CategoryRepo categoryRepo;
    private final ProductRepo productRepo;

    @EventHandler
    public void handleCreateProductEvent(CreateProductEvent createProductEvent) {

        Category category = categoryRepo.findById(createProductEvent.categoryId()).get();

        Product product = Product.builder()
                .id(createProductEvent.id())
                .name(createProductEvent.name())
                .price(createProductEvent.price())
                .quantity(createProductEvent.quantity())
                .status(createProductEvent.productStatus())
                .category(category)
                .build();

        productRepo.save(product);
    }


    @EventHandler
    public void handleReserveProductEvent(ProductReservedEvent productReservedEvent) {
        Product product = productRepo.findById(productReservedEvent.productId()).get();
        product.setQuantity(product.getQuantity() - productReservedEvent.quantity());
        productRepo.save(product);
    }



}
