package com.enset.inventoryservice.command.aggregate;

import com.enset.inventoryservice.command.commands.CreateProductCommand;
import com.enset.inventoryservice.events.CreateProductEvent;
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

    @CommandHandler
    public ProductAggregate(CreateProductCommand createProductCommand) {
        AggregateLifecycle.apply(new CreateProductEvent(
                createProductCommand.id(),
                createProductCommand.produitDTO().name(),
                createProductCommand.produitDTO().price(),
                createProductCommand.produitDTO().quantity(),
                createProductCommand.produitDTO().status(),
                createProductCommand.produitDTO().categoryId()
        ));
    }

    @EventSourcingHandler
    public void handle(CreateProductEvent createProductEvent) {
        productId = createProductEvent.id();
    }
}
