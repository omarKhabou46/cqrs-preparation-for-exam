package com.enset.inventoryservice.command.aggregate;

import com.enset.inventoryservice.command.commands.CreateProductCommand;
import com.enset.inventoryservice.command.commands.ReserveProductCommand;
import com.enset.inventoryservice.events.CreateProductEvent;
import com.enset.inventoryservice.events.ProductReservationRejectedEvent;
//import com.enset.inventoryservice.events.ProductReservedEvent;
import com.enset.shared.ProductReservedEvent;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor @AllArgsConstructor
public class ProductAggregate {

    @AggregateIdentifier
    private String productId;
    private long quantity;
    private double unitPrice;
    private double discount;

    @CommandHandler
    public ProductAggregate(CreateProductCommand createProductCommand) {

        AggregateLifecycle.apply(new CreateProductEvent(
                createProductCommand.id(),
                createProductCommand.produitDTO().name(),
                createProductCommand.produitDTO().price(),
                createProductCommand.produitDTO().quantity(),
                createProductCommand.produitDTO().status(),
                createProductCommand.produitDTO().categoryId(),
                createProductCommand.produitDTO().discount()
        ));
    }

    @EventSourcingHandler
    public void handle(CreateProductEvent createProductEvent) {

        productId = createProductEvent.id();
        quantity = createProductEvent.quantity();
        unitPrice = createProductEvent.price();
        discount = createProductEvent.discount();
    }

    @CommandHandler
    public void handleReserProductCommand(ReserveProductCommand reserveProductCommand) {
        if (quantity >= reserveProductCommand.quantity()) {
            AggregateLifecycle.apply(new ProductReservedEvent(
                    reserveProductCommand.productId(),
                    reserveProductCommand.orderId(),
                    reserveProductCommand.quantity(),
                    unitPrice,
                    discount

            ));
        }else {
            AggregateLifecycle.apply(new ProductReservationRejectedEvent(
                    reserveProductCommand.productId(),
                    reserveProductCommand.orderId(),
                    "stock insuffisant"
            ));
        }
    }

    @EventSourcingHandler
    public void handle(ProductReservedEvent productReservedEvent) {
        productId = productReservedEvent.productId();
        quantity -= productReservedEvent.quantity();

    }

}
