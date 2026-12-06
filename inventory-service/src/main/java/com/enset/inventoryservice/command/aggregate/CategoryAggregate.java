package com.enset.inventoryservice.command.aggregate;

import com.enset.inventoryservice.command.commands.CreateCategoryCommand;
import com.enset.inventoryservice.events.CreateCategoryEvent;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor @AllArgsConstructor
public class CategoryAggregate {

    @AggregateIdentifier
    private String categoryId;

    @CommandHandler
    public CategoryAggregate(CreateCategoryCommand createCategoryCommand) {
        AggregateLifecycle.apply(new CreateCategoryEvent(
                createCategoryCommand.id(),
                createCategoryCommand.categoryDTO().name(),
                createCategoryCommand.categoryDTO().desc()
        ));
    }

    @EventSourcingHandler
    public void handle(CreateCategoryEvent createCategoryEvent) {
        categoryId = createCategoryEvent.id();
    }
}
