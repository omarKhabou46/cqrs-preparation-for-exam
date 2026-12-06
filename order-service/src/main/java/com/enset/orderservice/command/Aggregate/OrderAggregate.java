package com.enset.orderservice.command.Aggregate;

import com.enset.orderservice.commands.ConfiremedOrderCommand;
import com.enset.orderservice.commands.CreateOrderCommand;
import com.enset.orderservice.enumiration.OrderStatus;
import com.enset.orderservice.events.ConfirmedOrderEvent;
import com.enset.orderservice.events.CreateOrderEvent;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor @AllArgsConstructor
public class OrderAggregate {
    @AggregateIdentifier
    private String orderId;
    private OrderStatus status;

    @CommandHandler
    public OrderAggregate(CreateOrderCommand createOrderCommand) {
        AggregateLifecycle.apply(new CreateOrderEvent(
                createOrderCommand.id(),
                createOrderCommand.clientId(),
                createOrderCommand.orderStatus(),
                createOrderCommand.addressDelivery(),
                createOrderCommand.deleveryDate(),
                createOrderCommand.orderDate(),
                createOrderCommand.itemsDTOS()
        ));
    }



    @EventSourcingHandler
    public void handle(CreateOrderEvent createOrderEvent) {
        orderId = createOrderEvent.id();
        status = createOrderEvent.orderStatus();
    }

    @CommandHandler
    public void handleConfirmedCommand(ConfiremedOrderCommand confiremedOrderCommand) {
        AggregateLifecycle.apply(new ConfirmedOrderEvent(
           confiremedOrderCommand.id()
        ));
    }

    @EventSourcingHandler
    public void handle(ConfiremedOrderCommand confiremedOrderCommand) {
        orderId = confiremedOrderCommand.id();
        status = OrderStatus.CONFIREMED;
    }

}
